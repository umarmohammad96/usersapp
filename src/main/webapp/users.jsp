<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.app.model.User" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Users</title>

<style>

body{

    font-family: Arial;
    margin: 40px;
}

table{

    border-collapse: collapse;
    width: 60%;
}

th, td{

    border: 1px solid black;
    padding: 10px;
    text-align: center;
}

th{

    background-color: lightgray;
}

a{

    text-decoration: none;
}

</style>

</head>

<body>

<h2>All Users</h2>

<table>

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Delete</th>
</tr>

<%
    List<User> list = (List<User>) request.getAttribute("users");
    for (User u : list) {
%>

<tr>

    <td><%= u.getId() %></td>

    <td><%= u.getName() %></td>

    <td><%= u.getEmail() %></td>

    <td>
        <a href="deleteUser?id=<%= u.getId() %>">
            Delete
        </a>
    </td>

</tr>

<%

    }

%>

</table>

<br><br>

<a href="dashboard.jsp">
    Back
</a>

</body>
</html>
