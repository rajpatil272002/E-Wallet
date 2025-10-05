package servlet;

import dao.TransactionDAO;
import model.Account;
import model.Transaction;
import model.User;
import service.AccountService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/history")
public class HistoryServlet extends HttpServlet {
    private AccountService accountService = new AccountService();
    private TransactionDAO txDao = new TransactionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("currentUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        User u = (User) s.getAttribute("currentUser");
        Account acc = accountService.getAccountForUserId(u.getId());
        if (acc != null) {
            List<Transaction> list = txDao.getTransactionsByAccountId(acc.getId());
            req.setAttribute("transactions", list);
        }
        req.getRequestDispatcher("/history.jsp").forward(req, resp);
    }
}
