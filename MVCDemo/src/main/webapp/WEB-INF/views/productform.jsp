<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manage Product</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr" crossorigin="anonymous">
</head>
<body>
	<div class="container">
		<h1 class="alert alert-success">${product.id==0?'Add':'Edit'} Product</h1>
		<form method="post" action="${pageContext.request.contextPath}/products/${product.id==0?'add':'update'}">
			<div class="row">
			<div class="col">
				<input type="hidden" name="id" class="form-control" value="${product.id}"/>
			</div>
		</div>
		<div class="row my-3">
			<div class="col">
				<input type="text" name="name" placeholder="Enter Name Here" class="form-control" 
				value="${product.name}"/>
			</div>
			<div class="col">
				<input type="text" name="price" placeholder="Enter Price Here" class="form-control" 
				value="${product.price }"/>
			</div>
		</div>
		<div class="row">
			<div class="col">
				<button type="reset" class="btn btn-warning mx-3">Reset</button>
				<button type="submit" class="btn btn-success">Submit</button>
			</div>
		</div>
		</form>
	</div>
</body>
</html>