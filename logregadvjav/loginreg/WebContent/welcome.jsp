<%@ page language="java" %>
<%@ page session="true" %>
<html>
<head><title>Welcome</title></head>
<body>
  <h2>Welcome, <%= session.getAttribute("userName") %>!</h2>
  <p>You are successfully logged in.</p>
  <a href="login.jsp">Logout</a>
</body>
</html>