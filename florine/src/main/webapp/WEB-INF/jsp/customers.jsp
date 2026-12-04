<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>customers</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
	<h2>CUSTOMERS</h2>
	<c:if test="${customers.size()==0 }">
		<h2>NO RECORD!!!</h2>
	</c:if>
	<c:if test="${customers.size() gt 0 }">
		<table border="1">
			<tr>
				<th>Customer Name</th>
				<th>Customer Address</th>
				<th>Customer Mobile</th>
				<th>Actions</th>
			</tr>

			<c:forEach var="cust" items="${customers}">
				<tr>
					<td>${cust.customerName}</td>
					<td>${cust.customerAddress}</td>
					<td>${cust.customerMobile}</td>
					<td><a href="/editCustomer/${cust.customerId }">Edit</a>
					 <a href="/deleteCustomer/${cust.customerId }">Delete</a>
					 </td>
				</tr>
			</c:forEach>
		</table>
		<br>
	</c:if>
	<button onclick="location.href='/addCustomer'">Add Customer</button>
	<br>
	<a href="/">Go to Dashboard</a>
</body>
</html>