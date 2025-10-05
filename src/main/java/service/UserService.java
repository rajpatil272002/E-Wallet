package service;

import dao.AccountDAO;
import dao.UserDAO;
import model.User;

public class UserService {
    private UserDAO userDAO = new UserDAO();
    private AccountDAO accountDAO = new AccountDAO();

    // register: create user then create an account with initial balance
    public boolean registerUser(User user, double initialBalance) {
        // check username exists
        if (userDAO.findByUsername(user.getUsername()) != null) {
            return false; // username taken
        }
        boolean created = userDAO.createUser(user);
        if (!created) return false;
        // create account entry
        return accountDAO.createAccountForUser(user.getId(), initialBalance);
    }

    // validate login (returns User on success)
    public User authenticate(String username, String password) {
        User u = userDAO.findByUsername(username);
        if (u != null && u.getPassword().equals(password)) {
            return u;
        }
        return null;
    }
}
