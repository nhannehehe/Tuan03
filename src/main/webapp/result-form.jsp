<%--
  Created by IntelliJ IDEA.
  User: nhand
  Date: 9/8/2025
  Time: 6:27 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:useBean id="student" class="iuh.fit.se.tuan03.Bai01.model.Student" scope="request"/>
<!DOCTYPE html>
<html>
<head>
    <title>Registration Result</title>
</head>
<body>
<h2>Registration Details</h2>
First Name: <jsp:getProperty name="student" property="firstName"/><br>
Last Name: <jsp:getProperty name="student" property="lastName"/><br>
Date of Birth: <jsp:getProperty name="student" property="dateOfBirth"/><br>
Email: <jsp:getProperty name="student" property="email"/><br>
Mobile Number: <jsp:getProperty name="student" property="mobileNumber"/><br>
Gender: <jsp:getProperty name="student" property="gender"/><br>
Address: <jsp:getProperty name="student" property="address"/><br>
City: <jsp:getProperty name="student" property="city"/><br>
Pin Code: <jsp:getProperty name="student" property="pinCode"/><br>
State: <jsp:getProperty name="student" property="state"/><br>
Country: <jsp:getProperty name="student" property="country"/><br>
Hobbies:
<c:forEach var="hobby" items="${student.hobbies}">
    ${hobby}
</c:forEach><br>
Courses: <jsp:getProperty name="student" property="courses"/><br>
</body>
</html>
