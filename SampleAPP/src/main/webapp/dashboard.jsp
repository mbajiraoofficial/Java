<%@page import="com.sample.Models.User"%>
<%@page import="java.util.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User List</title>
</head>
<body>

<h2>User List</h2>

<!-- Display logged-in user info -->
<%
    Cookie[] cookies = request.getCookies();
    String fullName = "Guest"; // Default name
    String email = "Not Available"; // Default email

    // Decode the cookie values if present
    if (cookies != null) {
        for (Cookie cookie : cookies) {
            if ("fullName".equals(cookie.getName())) {
                fullName = java.net.URLDecoder.decode(cookie.getValue(), "UTF-8");
            } else if ("email".equals(cookie.getName())) {
                email = java.net.URLDecoder.decode(cookie.getValue(), "UTF-8");
            }
        }
    }
%>

<div>
    <p>Welcome, <%= fullName %> (<%= email %>)</p>
</div>

<!-- Logout Button -->
<a href="logout">Logout</a><br><br>

<a href="add">Add New User</a><br><br>

<table border="1">
        <thead>
            <tr>
                <th>Name</th>
                <th>Email</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<User> users = (List<User>) request.getAttribute("users");
                for (User user : users) {
            %>
                <tr>
                    <td><%= user.getName() %></td>
                    <td><%= user.getEmail() %></td>
                    <td>
                        <a href="edit?id=<%= user.getId() %>">Edit</a> |
                        <a href="delete?id=<%= user.getId() %>">Delete</a>
                    </td>
                </tr>
            <%
                }
            %>
        </tbody>
    </table>

</body>
</html>
