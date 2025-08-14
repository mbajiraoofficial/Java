<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <h1>Data Received is:</h1>
    <h3>
    	First Name:
    	<%= request.getParameter("firstname") %>
    </h3>
    <h3>
    	Last Name:
    	<%= request.getParameter("lastname") %>
    </h3>
    
    <hr/>
    <h3>
    	First Name: ${param.firstname}
    </h3>
    <h3>
    	Last Name: ${param.lastname}
    </h3>
</body>
</html>