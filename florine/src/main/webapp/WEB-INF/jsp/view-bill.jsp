<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>view-bill</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
	<h2>BILL</h2>
	Bill No          : ${main.billNo }<br>
	Date             :  ${main.saleDate }<br>
	Customer Name    :  ${customerMap[main.customerId] }<br><br>
	
	<table border="1">
	<tr>
	<th>Flower Name</th>
	<th>Quantity</th>
	<th>Rate</th>
	<th>Amount</th>
	</tr>
	
	<c:forEach var="item" items="${items}">
	<tr>
	<td>${flowerMap[item.flowerId]}</td>
	<td>${item.qty }</td>
	<td>${item.rate }</td>
	<td>${item.qty*item.rate }</td>
	</tr>
	</c:forEach>
	</table><br>
	
	Total : ${main.saleTotalAmt }<br><br>
	
	<form action="/savePayment" method="post">
	<input type="hidden" name="saleId" value="${main.saleId }">
	<select name="paymentMode" required>
	<option value="" selected disabled>Payment Mode</option>
	<option value="cash">Cash</option>
	<option value="upi">UPI</option>
	<option value="card">Card</option>
	</select>
	<input type="submit" value="Pay"/>
	</form>
	
	<a href="/bills">Add New Bill...</a><br>
	<a href="/billHistory">See Bill History</a><br>
	<a href="/">Go to Dashboard</a>
	
	
</body>
</html>