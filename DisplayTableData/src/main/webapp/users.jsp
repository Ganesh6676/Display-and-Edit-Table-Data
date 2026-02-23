<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.app.model.User"%>

<!-- JSTL core tag library -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<title>User List</title>
</head>
<body>

	<h2>All Users</h2>
	
	<c:if test="${not empty sessionScope.msg}">
    
    <p style="color:green;">
        ${sessionScope.msg}
    </p>

    <!-- Remove message after displaying -->
    <c:remove var="msg" scope="session"/>

</c:if>

	<c:choose>
		<c:when test="${empty users}">
			<p>No users found.</p>
		</c:when>
		<c:otherwise>
			<table border=1 cellpadding=5>

				<tr>
					<th>Id</th>
					<th>Name</th>
					<th>Email</th>
					<th>Phone</th>
					<th>City</th>
					<th>Edit</th>
				</tr>

				<!-- Loop through users list -->
				<c:forEach var="user" items="${users }">
				<tr>
				    <td>${user.id }</td>
					<td>${user.name }</td>
					<td>${user.email }</td>
					<td>${user.phone }</td>
					<td>${user.city }</td>
					<td><a href="EditUser?id=${user.id }"><img src="images/edit.png" alt="edit" height="60px" width="60px"></a>
				</tr>
				</c:forEach>
				
			</table>
		</c:otherwise>
	</c:choose>
</body>

</html>