package service;

import dao.AccountDAO;
import dao.UserDAO;
import model.Account;
import model.User;

public class AccountService {
    private AccountDAO accountDAO = new AccountDAO();
    private UserDAO userDAO = new UserDAO();

    public Account getAccountForUserId(int userId) {
        return accountDAO.getAccountByUserId(userId);
    }

    // transfer by senderUserId -> recipientUsername
    public boolean transferByUsername(int senderUserId, String recipientUsername, double amount) {
        User recipient = userDAO.findByUsername(recipientUsername);
        if (recipient == null) return false;

        Account from = accountDAO.getAccountByUserId(senderUserId);
        Account to = accountDAO.getAccountByUserId(recipient.getId());
        if (from == null || to == null) return false;

        return accountDAO.transferFunds(from.getId(), to.getId(), amount);
    }
}
