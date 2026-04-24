<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Login</title>
</head>
<body>

<h2>Login</h2>

<form action="<%=request.getContextPath()%>/validateLogin" method="post">
    SSN:
    <input type="text" name="ssn" required>
    <input type="submit" value="Login">
</form>

</body>
</html>
