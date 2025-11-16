<%-- Author: Naveen --%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head><title>Books List</title></head>
<body>
<h2>Available Books</h2>

<table border="1">
    <tr><th>ID</th><th>Title</th><th>Author</th><th>Price</th></tr>
    <c:forEach var="b" items="${books}">
        <tr>
            <td>${b.bookId}</td>
            <td>${b.title}</td>
            <td>${b.author}</td>
            <td>${b.price}</td>
        </tr>
    </c:forEach>
</table>

<br/>
<a href="${pageContext.request.contextPath}/book/add">Add New Book</a>
</body>
</html>
