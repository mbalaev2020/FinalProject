<%@ page import="java.util.*, FINAL.*" %>

<%
    List<ClassesBean> classes =
        (List<ClassesBean>) request.getAttribute("classes");
    String ssn = (String) request.getAttribute("ssn");
%>

<form action="registerClassAction" method="post">

    <input type="hidden" name="ssn" value="<%= ssn %>">

    Course:
    <select name="courseID">
        <% for (ClassesBean c : classes) { %>
            <option value="<%= c.getCourseID() %>">
                <%= c.getCourseID() %> - <%= c.getTitle() %>
            </option>
        <% } %>
    </select>

    Grade:
    <select name="grade">
        <option>A</option>
        <option>B</option>
        <option>C</option>
    </select>

    <input type="submit" value="Register">
</form>

<%-- makhmud balaev --%>
