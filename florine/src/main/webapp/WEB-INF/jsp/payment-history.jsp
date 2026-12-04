<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>payment-List-History</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
	<h2>PAYMENT-HISTORY</h2>
	<c:if test="${payments.size()==0}">
		<h2>NO RECORDS FOUND!!!</h2>
	</c:if>
	<c:if test="${payments.size() gt 0 }">
		<table border="1">
			<tr>
				<th>Payment Date</th>
				<th>Payment Mode</th>
				<th>view Bill</th>
			</tr>

			<c:forEach var="pay" items="${payments}">
				<tr>
					<td>${pay.paymentDate }</td>
					<td>${pay.paymentMode }</td>
					<td>
					<a href="/bill-details/${pay.saleId}">View Bill</a>
					</td>
				</tr>
			</c:forEach>

		</table>
	</c:if>
	
	<a href="/bills">Add New Bill...</a><br>
	<a href="/billHistory">See Bill History</a><br>
	<a href="/">Go to Dashboard</a>
</body>
</html>