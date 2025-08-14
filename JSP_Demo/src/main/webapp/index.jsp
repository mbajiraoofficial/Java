<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
 <%@ page import="java.util.*" %>   
 <%@ page import="java.time.*" %>
 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Hello World!</h1>
	<h1>Time On Server: <%= new Date() %></h1>
	<%
		int Currentyear=Year.now().getValue();
		if(Year.isLeap(Currentyear))
		{
			out.println("<h1>Its a Leap Year</h1>");
		}
		else{
			out.println("<h1>Its NOT a Leap Year</h1>");
		}
	%>
	
	<h1>Browser Details:</h1>
	<h3>
		<%= request.getHeader("User-Agent") %>
	</h3>
	<hr/>
	<h1>Browser Language:</h1>
	<h3>
		<%= request.getLocale() %>
	</h3>
	<hr/>
	<h3>
		Local Address: <%= request.getLocalAddr() %>
	</h3>
	<hr/>
	<h3>
		Server Port: <%= request.getServerPort() %>
	</h3>
</body>
</html>