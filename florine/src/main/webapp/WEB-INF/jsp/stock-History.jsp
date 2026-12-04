<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Stock-History</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
		<h2>STOCK-HISTORY</h2>
		<c:if test="${stockHistory.size()==0}">
		<h2>NO RECORD!!!</h2>
		</c:if>
			<c:if test="${stockHistory.size() gt 0}">
			<table border="1">
			<tr>
			<th>Flower Name</th>
			<th>Stock Date</th>
			<th>Quantity[Kg]</th>
			</tr>
			
			<c:forEach var="stockHis" items="${stockHistory }">
			<tr>
			<td>${flowerMap[stockHis.flowerId] }</td>
			<td>${stockHis.stockDate }</td>
			<td>${stockHis.stockPerDate }</td>
			</tr>
			</c:forEach>
			
			</table>
			</c:if>
	<a href="/stocks">Update Stock...</a><br>
	<a href="/">Go to Dashboard...</a>

</body>
</html>