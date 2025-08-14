<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>User Login</h1>
    <form method="post" action="login">
      UserId:
      <input type="text" name="userid"/>
      <br/>
      Password:
      <input type="password" name="password"/>
      <br/>
      <button type="reset">Reset</button>
      <button type="submit">Login</button>
    </form>
    
    <p style="color:red">
      ${errorMessage!=null?errorMessage:""} 
    </p>
</body>
</html>