<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="com.app.model.User"%>

<!-- JSTL core tag library -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit user</title>
</head>
<body>

<h2> Edit user details</h2>

<form action="UpdateUser" method="post">

        <!-- Hidden ID -->
        <input type="hidden" name="id" value="${user.id }">

        <label>Name:</label><br>
        <input type="text" name="name" value="${user.name }"><br><br>

        <label>Email:</label><br>
        <input type="email" name="email" value="${user.email }"><br><br>

        <label>Phone:</label><br>
        <input type="text" name="phone" value="${user.phone }"><br><br>

        <label>City:</label><br>
        <input type="text" name="city" value="${user.city }"><br><br>

        <input type="submit" value="Update User">


</form>

</body>
</html>