<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head><title>Register</title></head>
<body>
<h2>Register</h2>
<c:if test="${not empty error}">
  <p style="color:red">${error}</p>
</c:if>
<form method="post" action="register">
  Username: <input name="username" required/><br/>
  Password: <input name="password" type="password" required/><br/>
  Full name: <input name="fullname"/><br/>
  Email: <input name="email" type="email"/><br/>
  Initial Balance: <input name="initialBalance" value="0"/><br/>
  <button type="submit">Register</button>
</form>
</body>
</html>
