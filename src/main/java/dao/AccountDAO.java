package dao;

import model.Account;
import model.Transaction;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    public boolean createAccountForUser(int userId, double initialBalance) {
        String sql = "INSERT INTO accounts (user_id, balance) VALUES (?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, userId);
            ps.setDouble(2, initialBalance);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Account getAccountByUserId(int userId) {
        String sql = "SELECT * FROM accounts WHERE user_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Account(rs.getInt("id"), rs.getInt("user_id"), rs.getDouble("balance"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Account getAccountById(int accountId) {
        String sql = "SELECT * FROM accounts WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Account(rs.getInt("id"), rs.getInt("user_id"), rs.getDouble("balance"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Atomic transfer between two accounts (uses transactions)
    public boolean transferFunds(int fromAccountId, int toAccountId, double amount) {
        String selectSql = "SELECT balance FROM accounts WHERE id = ?";
        String updateSql = "UPDATE accounts SET balance = ? WHERE id = ?";

        Connection conn = null;
        try {
            conn = DBUtil.getConnection();
            conn.setAutoCommit(false);

            double fromBalance;
            double toBalance;

            // read from-account balance
            try (PreparedStatement ps = conn.prepareStatement(selectSql)) {
                ps.setInt(1, fromAccountId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) { conn.rollback(); return false; }
                    fromBalance = rs.getDouble("balance");
                }
            }

            if (fromBalance < amount) { conn.rollback(); return false; }

            // read to-account balance
            try (PreparedStatement ps = conn.prepareStatement(selectSql)) {
                ps.setInt(1, toAccountId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) { conn.rollback(); return false; }
                    toBalance = rs.getDouble("balance");
                }
            }

            // update from
            try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                ps.setDouble(1, fromBalance - amount);
                ps.setInt(2, fromAccountId);
                ps.executeUpdate();
            }

            // update to
            try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                ps.setDouble(1, toBalance + amount);
                ps.setInt(2, toAccountId);
                ps.executeUpdate();
            }

            // insert transaction rows
            TransactionDAO tdao = new TransactionDAO();
            Transaction debit = new Transaction(0, fromAccountId, "DEBIT", amount, new java.util.Date(), "Transfer to account " + toAccountId);
            Transaction credit = new Transaction(0, toAccountId, "CREDIT", amount, new java.util.Date(), "Transfer from account " + fromAccountId);
            tdao.addTransaction(conn, debit);
            tdao.addTransaction(conn, credit);

            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            return false;
        } finally {
            if (conn != null) {
                try { conn.setAutoCommit(true); conn.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    public List<Account> listAllAccounts() {
        String sql = "SELECT * FROM accounts";
        List<Account> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Account(rs.getInt("id"), rs.getInt("user_id"), rs.getDouble("balance")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
