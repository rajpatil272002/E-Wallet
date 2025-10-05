package dao;

import model.Transaction;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TransactionDAO {

    // add transaction using an existing connection (participates in current DB transaction)
    public boolean addTransaction(Connection conn, Transaction tx) throws SQLException {
        String sql = "INSERT INTO transactions (account_id, type, amount, timestamp, description) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, tx.getAccountId());
            ps.setString(2, tx.getType());
            ps.setDouble(3, tx.getAmount());
            ps.setTimestamp(4, new Timestamp(tx.getTimestamp().getTime()));
            ps.setString(5, tx.getDescription());
            return ps.executeUpdate() > 0;
        }
    }

    // convenience method (opens its own connection)
    public boolean addTransaction(Transaction tx) {
        try (Connection conn = DBUtil.getConnection()) {
            return addTransaction(conn, tx);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Transaction> getTransactionsByAccountId(int accountId) {
        String sql = "SELECT * FROM transactions WHERE account_id = ? ORDER BY timestamp DESC";
        List<Transaction> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Transaction t = new Transaction();
                    t.setId(rs.getInt("id"));
                    t.setAccountId(rs.getInt("account_id"));
                    t.setType(rs.getString("type"));
                    t.setAmount(rs.getDouble("amount"));
                    Timestamp ts = rs.getTimestamp("timestamp");
                    t.setTimestamp(ts != null ? new Date(ts.getTime()) : new Date());
                    t.setDescription(rs.getString("description"));
                    list.add(t);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
