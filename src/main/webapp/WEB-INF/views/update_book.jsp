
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
    <f:form method="post" modelAttribute="book" action="/book/update">
        <div class="form-group">
            <label>ID</label>
            <f:input path="id" class="form-control" readonly="true"/>
                <%--readonly chỉ cho đọc, không cho sửa--%>
        </div>
        <div class="form-group">
            <label>Title</label>
            <f:input path="bookTitle" class="form-control"/>
        </div>
        <div class="form-group">
            <label>Price</label>
            <f:input path="bookPrice" class="form-control"/>
        </div>
        <div class="form-group">
            <label>Author</label>
            <f:input path="bookAuthor" class="form-control"/>
        </div>
        <div class="form-group">
            <label>CatalogName</label>
            <f:input path="category.catalogName" class="form-control" readonly="true"/>
        </div>
        <%--
        Bắt buộc phải lấy catalogId Khi submit Spring sẽ gắn book.getCategory().setId(...).
       Hibernate sẽ hiểu đây là Category đã tồn tại → không tạo mới nữa.
        nếu không nó sẽ tạo mới một catalog,
        nhưng catalog đó chưa lưu vào database, nên sẽ sinh ra lỗi

        --%>
        <f:hidden path="category.catalogId"/>
        <button type="submit" class="btn btn-primary">Update</button>
    </f:form>

</div>

</body>
</html>
