<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>add-Flower-Rate</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
	<form:form action="/saveRate" method="post" modelAttribute="flower">
	<form:hidden path="flowerId" />
	Name:${flower.flowerName}<br>
	Rate:<input type="number" name="flowerRate"/>
	Date:<input type="date" name="dateFlowerRate"/>
		<input type="submit" value="save"/>
	</form:form>

</body>
</html>