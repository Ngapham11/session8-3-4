<%--
  Created by IntelliJ IDEA.
  User: phuch
  Date: 11/3/2025
  Time: 9:32 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="f" uri="http://www.springframework.org/tags/form" %>
<!doctype html>
<html lang="en">
<head>
    <title>Title</title>
    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">

    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
</head>
<body>
<div class="container">
    <f:form method="post" modelAttribute="category" action="/categories/save_category">
        <div class="form-group">
            <label>Name</label>
            <f:input path="catalogName" class="form-control"/>
        </div>
        <div class="form-group">
            <label>Description</label>
            <f:input path="catalogDescription" class="form-control"/>
        </div>
        <div class="form-group">
            <label>Status</label>
            <f:input path="catalogStatus" class="form-control"/>
        </div>
        <button type="submit" class="btn btn-primary">Thêm mới</button>
    </f:form>

</div>

</body>
</html>
