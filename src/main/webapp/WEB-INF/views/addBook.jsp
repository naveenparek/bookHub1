<%-- Author: Naveen --%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head><title>Add Book</title></head>
<body>
<h2>Add New Book</h2>

<form:form method="post" action="${pageContext.request.contextPath}/book/save" modelAttribute="book">
    <table>
        <tr><td>Title:</td><td><form:input path="title"/></td></tr>
        <tr><td>Author:</td><td><form:input path="author"/></td></tr>
        <tr><td>Price:</td><td><form:input path="price"/></td></tr>
        <tr><td colspan="2"><input type="submit" value="Add Book"/></td></tr>
    </table>
</form:form>

<br/>
<a href="${pageContext.request.contextPath}/book/list">View Books</a>
</body>
</html>
