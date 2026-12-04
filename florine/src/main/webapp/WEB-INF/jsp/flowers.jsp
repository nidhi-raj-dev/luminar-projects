<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>flowers</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
<h2>FLOWERS</h2>
	<c:if test="${flowers.size()==0}">
		<h2>NO RECORD!!!</h2>
	</c:if>
	<c:if test="${flowers.size() gt 0}">
	<table border="1">
		<tr>
		<th>Flower Name</th>
		<th>Actions</th>
		</tr>
		
	<c:forEach var="flower" items="${flowers}">
		<tr>
		<td>${flower.flowerName}</td>
		<td>
		<a href="/editFlower/${flower.flowerId}">Edit</a>
		<a href="/deleteFlower/${flower.flowerId}">Delete</a>
		<a href="/updateFlowerRate/${flower.flowerId}">Update flower Rate</a>
		</td>
		</tr>
	</c:forEach>
	
	</table><br>
	</c:if>

	<button onclick="location.href='/addFlower'">Add flower</button><br>
	<a href="/flowerRates">See Flower Rate History</a><br>
	<a href="/">Go to Dashboard...</a>
</body>
</html>