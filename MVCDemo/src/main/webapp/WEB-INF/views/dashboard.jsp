<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core"
  prefix="c" %>
  
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr" crossorigin="anonymous">

</head>
<body>
	<h1 class="alert alert-success">Product List</h1>
	<div class="container mt-3">
		<a href="${pageContext.request.contextPath}/products/add" class="btn btn-success">Add New Product</a>
	</div>
	<div class="container mt-3">
	<table class="table table-responsive table-bordered table-hover">
		<thead>
			<tr class="table-success">
				<th>Id</th>
				<th>Name</th>
				<th>Price</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="prod" items="${productlist}">
				<tr>
					<td>${prod.id}</td>
					<td>${prod.name}</td>
					<td>${prod.price}</td>
					<td>
					<a href="${pageContext.request.contextPath}/products/edit/${prod.id}" class="btn btn-warning mx-2">Edit</a>
			
					<a href="${pageContext.request.contextPath}/products/delete/${prod.id}" class="btn btn-danger">Delete</a>
					</td>
				</tr>
			</c:forEach>
		</tbody>	
	</table>
	</div>
</body>
</html>