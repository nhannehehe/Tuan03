<%--
  Created by IntelliJ IDEA.
  User: nhand
  Date: 9/8/2025
  Time: 9:45 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title><fmt:message key="loginTitle" /></title>
</head>
<body>
<h2><fmt:message key="loginTitle" /></h2>
<form action="LoginServlet" method="POST">
    <label><fmt:message key="username" />:</label><br>
    <input type="text" name="username" required><br>
    <label><fmt:message key="password" />:</label><br>
    <input type="password" name="password" required><br>
    <input type="submit" value="<fmt:message key="login" />">
</form>
<br><a href="?lang=vi">Tiếng Việt</a> | <a href="?lang=en">English</a>
<fmt:setBundle basename="resources.messages" />
</body>
</html>