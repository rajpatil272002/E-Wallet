package servlet;

import model.User;
import service.AccountService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/transfer")
public class TransferServlet extends HttpServlet {
    private AccountService accountService = new AccountService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("currentUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        req.getRequestDispatcher("/transfer.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("currentUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        User sender = (User) s.getAttribute("currentUser");
        String recipient = req.getParameter("recipientUsername");
        String amountStr = req.getParameter("amount");

        double amount = 0;
        try { amount = Double.parseDouble(amountStr); } catch (Exception e) { amount = -1; }

        if (amount <= 0) {
            req.setAttribute("error", "Enter valid amount");
            req.getRequestDispatcher("/transfer.jsp").forward(req, resp);
            return;
        }

        boolean result = accountService.transferByUsername(sender.getId(), recipient, amount);
        if (result) {
            req.setAttribute("message", "Transfer successful");
        } else {
            req.setAttribute("error", "Transfer failed (insufficient funds or recipient not found)");
        }
        req.getRequestDispatcher("/transfer.jsp").forward(req, resp);
    }
}
