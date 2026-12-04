<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>add-Flower</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
	<form:form action="/saveFlower" method="post" modelAttribute="flower">
	<form:hidden path="flowerId" />
	Name:<form:input type="text" path="flowerName"/>
		<input type="submit" value="save"/>
		</form:form>
</body>
</html>