<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>add-Customer</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
	<form:form action="/saveCustomer" method="post" modelAttribute="customer">
		<form:hidden path="customerId" />
				Name:<form:input type="text" path="customerName"/>
				Address:<form:input type="text" path="customerAddress"/>
				Mobile:<form:input type="text" path="customerMobile"/>
		<input type="submit" value="save">
	</form:form>
</body>
</html>