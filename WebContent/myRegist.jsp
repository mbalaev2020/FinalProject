<%@ page import="java.util.List" %>
<%@ page import="FINAL.EnrollBean" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String studentName = (String) request.getAttribute("studentName");
    String studentPhone = (String) request.getAttribute("studentPhone");
    String ssn = (String) request.getAttribute("ssn");
    List<EnrollBean> enrolledClasses =
            (List<EnrollBean>) request.getAttribute("enrolledClasses");
%>

<%-- makhmud balaev --%>

<html>
<head>
    <title>My Registration</title>
</head>

<body>

<h2>My Registration</h2>

<b>Student</b><br><br>

SSN: <%= ssn %><br><br>
Name: <%= studentName %><br><br>

<b>Registered Classes</b><br><br>

<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>Course ID</th>
        <th>Title</th>
        <th>Grade</th>
        <th>Action</th>
    </tr>

    <%
        if (enrolledClasses != null) {
            for (EnrollBean e : enrolledClasses) {
    %>
    <tr>
        <td><%= e.getCourseID() %></td>
        <td><%= e.getTitle() %></td>
        <td><%= e.getGrade() %></td>
        <td>
            <form action="<%=request.getContextPath()%>/dropClass"
                  method="post">
                <input type="hidden" name="ssn" value="<%= ssn %>">
                <input type="hidden" name="courseID"
                       value="<%= e.getCourseID() %>">
                <input type="submit" value="Drop a Class">
            </form>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

<div class="buttons">
    <form action="<%=request.getContextPath()%>/registerClass"
          method="get">
        <input type="hidden" name="ssn" value="<%= ssn %>">
        <input type="submit" value="Enroll in a Class">
    </form>

    <form action="<%=request.getContextPath()%>/registLogin.jsp"
          method="get">
        <input type="submit" value="Exit / Logout">
    </form>
</div>

</body>
</html>
