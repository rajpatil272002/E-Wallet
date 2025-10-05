<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="model.Transaction" %>
<%@ page import="java.util.List" %>
<%
    List<Transaction> txs = (List<Transaction>) request.getAttribute("transactions");
%>
<!DOCTYPE html>
<html>
<head><title>Transactions</title></head>
<body>
<h2>Transaction History</h2>
<p><a href="dashboard">Back to Dashboard</a></p>
<table border="1">
  <tr><th>Time</th><th>Type</th><th>Amount</th><th>Description</th></tr>
  <c:forEach var="t" items="${transactions}">
    <tr>
      <td>${t.timestamp}</td>
      <td>${t.type}</td>
      <td>${t.amount}</td>
      <td>${t.description}</td>
    </tr>
  </c:forEach>
</table>
</body>
</html>
