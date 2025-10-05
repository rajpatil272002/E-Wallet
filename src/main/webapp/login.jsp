<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head><title>Login</title></head>
<body>
<h2>Login</h2>
<c:if test="${param.registered == 'true'}">
  <p style="color:green">Registration successful. Please login.</p>
</c:if>
<c:if test="${not empty error}">
  <p style="color:red">${error}</p>
</c:if>
<form method="post" action="login">
  Username: <input name="username"/><br/>
  Password: <input name="password" type="password"/><br/>
  <button type="submit">Login</button>
</form>
<p><a href="register">Register</a></p>
</body>
</html>
