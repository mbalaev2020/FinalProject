<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Registration Error</title></head>
<body>
    <h2>Registration Error</h2>
    <p><%= request.getAttribute("errorMessage") %></p>
    <a href="javascript:history.back()">Back</a>
    <br><br>
    <a href="<%=request.getContextPath()%>/registLogin.jsp">Exit to Login</a>
</body>
</html>
