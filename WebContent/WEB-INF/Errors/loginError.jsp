<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Login Error</title></head>
<body>
    <h2>Login Error</h2>
    <p><%= request.getAttribute("errorMessage") %></p>
    <a href="<%=request.getContextPath()%>/registLogin.jsp">Back to Login</a>
</body>
</html>
