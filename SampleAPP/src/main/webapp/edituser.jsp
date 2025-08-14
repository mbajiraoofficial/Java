<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sample.Models.User" %>
<html>
<head>
    <title>Update User</title>
</head>
<body>
<%

        User user = (User) request.getAttribute("user");
        
    %>
    <h2>Edit User Details</h2>
    <form action="edit" method="POST">
        <input type="hidden" name="id" value="<%= user.getId() %>">

        <label for="name">Name:</label>
        <input type="text" id="name" name="name" value="<%= user.getName() %>" required><br><br>

        <label for="email">Email:</label>
        <input type="email" id="email" name="email" value="<%= user.getEmail() %>" required><br><br>

        <button type="submit">Update User</button>
    </form>
</body>
</html>
