<%@page import="java.util.List"%>
<%@page import="com.sample.Models.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    
    <%
    	String sessionUserName=(String)session.getAttribute("userid");
        if(sessionUserName==null)
        {
        	response.sendRedirect("login");
        	return;
        }
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div style="text-align: right">
		Welcome, <%=sessionUserName %> |
		<a href="logout">Logout</a>
	</div>
	<hr/>

   <h1>----Users Data----</h1>
   
   <a href="add">Add New User</a>
   
   <br/><br/>
   
   <table border="1">
   		<thead>
   			<tr>
   				<th>Id</th>
   				<th>Name</th>
   				<th>E-Mail</th>
   				<th>Actions</th>
   			</tr>
   		</thead>
   		<tbody>
   			<%
                List<User> users = (List<User>) request.getAttribute("users");
                for (User user : users) {
            %>
                <tr>
                	<td><%= user.getId() %></td>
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