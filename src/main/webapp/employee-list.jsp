<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Employee" %>
<%
    List<Employee> list = (List<Employee>) request.getAttribute("list");
    String field = (String) request.getAttribute("field");
    String value = (String) request.getAttribute("value");

    if (field == null) {
        field = "name";
    }

    if (value == null) {
        value = "";
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employees</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<h1>Employee accounting system</h1>

<a href="employees?action=new">Add employee</a>

<form class="search" action="employees" method="get">
    <select name="field">
        <option value="name" <%= field.equals("name") ? "selected" : "" %>>Name</option>
        <option value="position" <%= field.equals("position") ? "selected" : "" %>>Position</option>
        <option value="salary" <%= field.equals("salary") ? "selected" : "" %>>Salary</option>
    </select>

    <input type="text" name="value" value="<%= value %>">
    <input type="submit" value="Search">
    <a href="employees">Reset</a>
</form>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Position</th>
        <th>Salary</th>
        <th>Actions</th>
    </tr>

    <% if (list != null) { %>
        <% for (Employee emp : list) { %>
            <tr>
                <td><%= emp.getId() %></td>
                <td><%= emp.getName() %></td>
                <td><%= emp.getPosition() %></td>
                <td><%= emp.getSalary() %></td>
                <td>
                    <a href="employees?action=edit&id=<%= emp.getId() %>">Edit</a>
                    <a href="employees?action=delete&id=<%= emp.getId() %>" onclick="return confirm('Delete this employee?')">Delete</a>
                </td>
            </tr>
        <% } %>
    <% } %>
</table>

</body>
</html>
