<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="model.Account" %>
<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("currentUser");
    if (user == null) { response.sendRedirect("login"); return; }
    Account acc = (Account) request.getAttribute("account");
%>
<!DOCTYPE html>
<html>
<head><title>Dashboard</title></head>
<body>
<h2>Welcome, <%= user.getFullname() != null ? user.getFullname() : user.getUsername() %></h2>
<p>Account Balance: <b><%= acc != null ? acc.getBalance() : 0.0 %></b></p>
<p><a href="transfer">Transfer Money</a> | <a href="history">Transaction History</a> | <a href="logout">Logout</a></p>
</body>
</html>
