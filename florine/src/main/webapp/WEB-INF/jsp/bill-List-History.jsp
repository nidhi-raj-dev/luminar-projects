<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>bill-List-History</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
	<h2>BILL-HISTORY</h2>
	<c:if test="${bills.size()==0}">
		<h2>NO RECORDS FOUND!!!</h2>
	</c:if>
	<c:if test="${bills.size() gt 0 }">
		<table border="1">
			<tr>
				<th>Customer Name</th>
				<th>Bill No</th>
				<th>Sale Date</th>
				<th>Amount</th>
				<th>view Bill</th>
			</tr>

			<c:forEach var="bill" items="${bills}">
				<tr>
					<td>${custMap[bill.customerId] }</td>
					<td>${bill.billNo }</td>
					<td>${bill.saleDate }</td>
					<td>${bill.saleTotalAmt }</td>
					<td>
					<a href="/bill-details/${bill.saleId}">View Bill</a>
					</td>
				</tr>
			</c:forEach>

		</table>
	</c:if>
	<a href="/bills">Add New Bill...</a><br>
	<a href="/">Go to Dashboard</a>
</body>
</html>