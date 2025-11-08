<%--
  Created by IntelliJ IDEA.
  User: phuch
  Date: 11/7/2025
  Time: 10:24 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
    <form class="form-inline" method="get">
        <div class="form-group">
            <input type="text" name="searchTitle" id="" class="form-control" placeholder="" >
            <button type="submit" >Tim kiem</button>
        </div>
    </form>
    <table class="table">
        <thead>
        <tr>
            <th>STT</th>
            <th>Author</th>
            <th>Price</th>
            <th>Title</th>
            <th>CatalogName</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${books}" var="book" varStatus="loop">
            <tr>
                <td scope="row">${book.id}</td>
                <td scope="row">${book.bookAuthor}</td>
                <td scope="row">${book.bookPrice}</td>
                <td scope="row">${book.bookTitle}</td>
                <td scope="row">${book.category.catalogName}</td>
                <td scope="row">
                    <a class="btn btn-primary"
                       href="${pageContext.request.contextPath}/book/update/id/${book.id}"
                       role="button">Update</a>

                    <a class="btn btn-danger"
                       href="${pageContext.request.contextPath}/book/delete/id/${book.id}"
                       role="button">Delete</a>

                </td>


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
            <c:forEach begin="1" end="${totalPage}" var="i">
                <li class="page-item active"><a class="page-link" href="?page=${i}">${i}</a></li>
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
