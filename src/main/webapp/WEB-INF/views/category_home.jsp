<%--
  Created by IntelliJ IDEA.
  User: phuch
  Date: 11/3/2025
  Time: 4:42 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
    <form class="form-inline" method="get">
        <div class="form-group">
            <label for=""></label>
            <input type="text" name="searchName" id="" class="form-control" >
            <button type="submit">Tìm kiếm</button>
        </div>
    </form>
    <a name="" id="" class="btn btn-primary" href="/category/add_category">Thêm mới danh mục</a>
    <table class="table">
        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Description</th>
            <th>Status</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${categoryList}" var="category">
            <tr>
                <td scope="row">${category.catalogId}</td>
                <td>${category.catalogName}</td>
                <td>${category.catalogDescription}</td>
                <td>${category.catalogStatus?'Hoạt động':'Không hoạt động'}</td>
                <td><a name="" class="btn btn-primary" href="/categories/update/id/${category.catalogId}" role="button">Sửa</a>
                <a name="" class="btn btn-danger" href="categories/delete/id/${category.catalogId}" onclick="">Xóa</a></td>
            </tr>
        </c:forEach>

        </tbody>
    </table>
    <nav aria-label="Page navigation">
        <ul class="pagination">
            <li class="page-item disabled">
                <a class="page-link" href="#" aria-label="Previous">
                    <span aria-hidden="true">&laquo;</span>
                    <span class="sr-only">Previous</span>
                </a>
            </li>
            <c:forEach begin="1" end="${totalPages}" var="i">
                <li class="page-item ${(page==i?"active":"")}"><a class="page-link" href="?page=${i}">${i}</a></li>
            </c:forEach>
            <li class="page-item">
                <a class="page-link" href="#" aria-label="Next">
                    <span aria-hidden="true">&raquo;</span>
                    <span class="sr-only">Next</span>
                </a>
            </li>
        </ul>
    </nav>
</div>
</body>
</html>