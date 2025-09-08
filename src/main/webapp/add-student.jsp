<%--
  Created by IntelliJ IDEA.
  User: nhand
  Date: 9/8/2025
  Time: 9:00 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <title>Add Student</title>
</head>
<body>
<h2>Add New Student</h2>
<form action="AddStudentServlet" method="POST">
  <label>First Name:</label><br>
  <input type="text" name="firstName" required><br>
  <label>Last Name:</label><br>
  <input type="text" name="lastName" required><br>
  <label>Email:</label><br>
  <input type="email" name="email" required><br>
  <label>Mobile Number:</label><br>
  <input type="text" name="mobileNumber" required><br>
  <input type="submit" value="Add Student">
</form>
<a href="registration-form.jsp">Back to Registration</a>
</body>
</html>
