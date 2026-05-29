<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.Employee" %>
<%
    Employee emp = (Employee) request.getAttribute("emp");
    String error = (String) request.getAttribute("error");

    boolean edit = emp != null;

    String name = edit ? emp.getName() : "";
    String position = edit ? emp.getPosition() : "";
    String salary = edit ? String.valueOf(emp.getSalary()) : "";
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee form</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<h1><%= edit ? "Edit employee" : "Add employee" %></h1>

<% if (error != null) { %>
    <p class="error"><%= error %></p>
<% } %>

<form action="employees" method="post">
    <% if (edit) { %>
        <input type="hidden" name="id" value="<%= emp.getId() %>">
        <input type="hidden" name="action" value="update">
    <% } else { %>
        <input type="hidden" name="action" value="insert">
    <% } %>

    <label>Name:</label>
    <input type="text" name="name" value="<%= name %>">

    <label>Position:</label>
    <input type="text" name="position" value="<%= position %>">

    <label>Salary:</label>
    <input type="text" name="salary" value="<%= salary %>">

    <input type="submit" value="Save">
</form>

<a href="employees">Back</a>

</body>
</html>
