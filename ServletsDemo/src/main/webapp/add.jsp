<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1>Add New User</h1>

	<form method="post" action="add">
		Name:
		<input type="text" name="name"/>
		<br/>
		E-mail:
		<input type="text" name="email"/>
		<br/>
		<button type="reset">Reset</button>
		<button type="submit">Add User</button>
	</form>
<br/><br/><br/>
<a href="users">Go Back</a>
</body>
</html>