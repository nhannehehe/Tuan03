<%--
  Created by IntelliJ IDEA.
  User: nhand
  Date: 9/8/2025
  Time: 6:09 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <title>Registration Form</title>
</head>
<body>
<form action="RegistrationServlet" method="GET" name="formDangKy">
  First Name: <input type="text" name="firstName" maxlength="30"><br>
  Last Name: <input type="text" name="lastName" maxlength="30"><br>
  Date of Birth:
  Day: <select name="day">
  <option value="01">01</option><option value="02">02</option>
</select>
  Month: <select name="month">
  <option value="01">01</option><option value="02">02</option>
</select>
  Year: <select name="year">
  <option value="1990">1990</option><option value="1991">1991</option>
</select><br>
  Email: <input type="email" name="email" maxlength="50"><br>
  Mobile Number: <input type="text" name="mobileNumber" maxlength="10"><br>
  Gender: <input type="radio" name="gender" value="Male"> Male
  <input type="radio" name="gender" value="Female"> Female<br>
  Address: <textarea name="address" rows="4" cols="20"></textarea><br>
  City: <input type="text" name="city" maxlength="30"><br>
  Pin Code: <input type="text" name="pinCode" maxlength="6"><br>
  State: <input type="text" name="state" maxlength="30"><br>
  Country: <select name="country">
  <option value="India">India</option>
</select><br>
  Hobbies: <input type="checkbox" name="hobbies" value="Drawing"> Drawing
  <input type="checkbox" name="hobbies" value="Singing"> Singing
  <input type="checkbox" name="hobbies" value="Dancing"> Dancing<br>
  Courses: <input type="radio" name="courses" value="BCA"> BCA
  <input type="radio" name="courses" value="B.Com"> B.Com
  <input type="radio" name="courses" value="B.Sc"> B.Sc
  <input type="radio" name="courses" value="B.A"> B.A<br>
  <input type="submit" value="Submit">
  <input type="reset" value="Reset">
</form>
</body>
</html>