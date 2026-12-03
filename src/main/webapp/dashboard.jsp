<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%> <% String user = (String) session.getAttribute("user");
if (user == null) { response.sendRedirect("login.html"); return; } %>
<!doctype html>
<html>
  <head>
    <title>Dashboard</title>
  </head>
  <body>
    <h2>Welcome <%= user %></h2>
    <hr />
    <h3>Add User</h3>
    <form action="addUser" method="post">
      Name: <input type="text" name="name" /><br /><br />
      Email: <input type="email" name="email" /><br /><br />
      <input type="submit" value="Add User" />
    </form>
    <br /><br />
    <a href="viewUsers">View Users</a>
    <br /><br />
    <a href="logout">Logout</a>
  </body>
</html>
