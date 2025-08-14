<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<html>
<head>
    <title>Product Form</title>
</head>
<body>
    <h2>${product.id == 0 ? "Add New Product" : "Edit Product"}</h2>

    <form:form method="post" modelAttribute="product" action="${pageContext.request.contextPath}/products/save">
        <form:hidden path="id" />

        <table>
            <tr>
                <td>Name:</td>
                <td><form:input path="name" /></td>
            </tr>
            <tr>
                <td>Price:</td>
                <td><form:input path="price" /></td>
            </tr>
            <tr>
                <td colspan="2">
                    <input type="submit" value="Save" />
                    
                </td>
            </tr>
        </table>
    </form:form>
    <a href="${pageContext.request.contextPath}/products">Go Back</a>
</body>
</html>
