<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>stock-Details</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
	<h2>STOCKS</h2>
	<c:if test="${stocks.size()==0}">
		<h2>NO RECORD!!!</h2>
	</c:if>
	<c:if test="${stocks.size() gt 0}">
		<table border="1">
			<tr>
				<th>Flower Name</th>
				<th>Flower Quantity[Kg]</th>
				<th>Add Stock</th>
			</tr>
			<c:forEach var="flower" items="${flowers }">
				<tr>
					<td>${ flower.flowerName}</td>
					<td>${ qtyMap[flower.flowerId]}</td>
					<!-- here,use Map<> to get qty with flower id -->
					<td><a href="/updateStock/${flower.flowerId}">Update Flower Stock</a></td>		
				</tr>
			</c:forEach>
		</table>
	</c:if>
	<a href="/">Go to Dashboard...</a><br>
	<a href="/stockHistory">See Stock History...</a>
</body>
</html>