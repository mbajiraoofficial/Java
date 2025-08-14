<%@page import="com.sample.Models.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%
    	User user=(User)request.getAttribute("user");
    
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h1>Edit User Details</h1>
	<form action="edit" method="post">
		Id:
		<input type="text" name="id" value="<%= user.getId() %>"
		 readonly="readonly"/>
		<br/>
		Name:
		<input type="text" name="name" value="<%= user.getName() %>"/>
		<br/>
		E-Mail:
		<input type="text" name="email" value="<%= user.getEmail() %>"/>
		<br/>
		<button type="reset">Reset</button>
		<button type="submit">Update User Details</button>
	</form>
</body>
</html>