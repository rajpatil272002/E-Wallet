<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head><title>Transfer</title></head>
<body>
<h2>Transfer Money</h2>
<c:if test="${not empty message}"><p style="color:green">${message}</p></c:if>
<c:if test="${not empty error}"><p style="color:red">${error}</p></c:if>

<form method="post" action="transfer">
  Recipient Username: <input name="recipientUsername" required/><br/>
  Amount: <input name="amount" required/><br/>
  <button type="submit">Send</button>
</form>
<p><a href="dashboard">Back to Dashboard</a></p>
</body>
</html>
