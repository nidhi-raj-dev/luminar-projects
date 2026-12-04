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
<h2>FLOWER-RATES</h2>
	<c:if test="${flowerRates.size()==0}" >
		<h2>NO RECORDS FOUND!!!</h2>
	</c:if>
	<c:if test="${flowerRates.size() gt 0 }">
		<table border="1">
		<tr>
		<th>Flower Name</th>
		<th>Date</th>
		<th>Flower Rate</th>
		</tr>
		
		<c:forEach var="Rate" items="${flowerRates}">
		<tr>
		<td>${flowerNameMap[Rate.flowerId] }</td>
		<td>${Rate.dateFlowerRate }</td>
		<td>${Rate.flowerRate }</td>
		</tr>
		</c:forEach>
		
		</table>
	</c:if>
	<a href="/flowers">Add More Flowers...</a><br>
	<a href="/">Go to Dashboard</a>
</body>
</html>