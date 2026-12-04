<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
	<form:form action="/saveStock" method="post" modelAttribute="flower">
		<form:hidden path="flowerId" />
	Name:${flower.flowerName}<br>
	Quantity:<input type="number" name="qty" step="0.01"/> <!-- step => allows decimal entry -->
		<input type="submit" value="save" />
	</form:form>
</body>
</html>