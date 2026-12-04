<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>bill-details</title>
<link rel="stylesheet" href="/css/inner.css">
</head>
<body>
	<h2>ENTER BILL DETAILS</h2>
	<form name="billForm" action="/saveBill" method="post" onsubmit="enableCustomer()">
	
	<select name="customerId" id="customerPick" required>   <!-- for selecting customer -->
	<option value="" selected disabled>Select Customer</option>
		
		<c:forEach var="cust" items="${customers}">
		<option value="${cust.customerId }">${cust.customerName }</option>
		</c:forEach>
	</select> <br><br>
	
	<select id="flowerPick" >   <!-- for selecting flower -->
	<option value="" selected disabled>Select Flower</option>
		
		<c:forEach var="flower" items="${flowers}">
		<option value="${flower.flowerId }">${flower.flowerName }</option>
		</c:forEach>
	</select><br><br>
	
	Quantity[Kg] : <input type="number" id="qtyPick" step=0.01 ><br><br>
	
	<button type="button" onclick="addToTable()">OK</button>
	<button type="button" onclick="clearPicker()">Add item</button><br><br>
	
	
	<table id="billTable" border="1" style="display:none">
		<thead>
			<tr>
				<th>Flower</th>
				<th>Quantity (kg)</th>
				<th>Remove</th>
			</tr>
		</thead>
		<tbody id="itemBody"></tbody>
	</table><br><br>
	
	<input type="submit" value="Save Bill"><br>
	
	</form>
	
	<a href="/billHistory">See Bill History</a>
	
	<script type="text/javascript">
	
	function addToTable(){
		var flowerSelect = document.getElementById("flowerPick");
		var qtyBox = document.getElementById("qtyPick");
		
		var flowerName = flowerSelect.options[flowerSelect.selectedIndex].text;

		var row = document.createElement("tr");

		// flower name + hidden flowerId
		var flowerCell = document.createElement("td");
		flowerCell.textContent = flowerName;
		var hiddenFlower = document.createElement("input");
		hiddenFlower.type = "hidden";
		hiddenFlower.name = "flowerId";
		hiddenFlower.value = flowerSelect.value;
		flowerCell.appendChild(hiddenFlower);

		// quantity + hidden qty
		var qtyCell = document.createElement("td");
		qtyCell.textContent = qtyBox.value;
		var hiddenQty = document.createElement("input");
		hiddenQty.type = "hidden";
		hiddenQty.name = "qty";
		hiddenQty.value = qtyBox.value;
		qtyCell.appendChild(hiddenQty);

		// remove button
		var removeCell = document.createElement("td");
		var removeBtn = document.createElement("button");
		removeBtn.type = "button";
		removeBtn.textContent = "Remove";
		removeBtn.onclick = function () {
			row.remove();
		};
		removeCell.appendChild(removeBtn);

		row.appendChild(flowerCell);
		row.appendChild(qtyCell);
		row.appendChild(removeCell);
		document.getElementById("itemBody").appendChild(row);

		// show the table (hidden until the first OK)
		document.getElementById("billTable").style.display = "";
		document.getElementById("customerPick").disabled = true;
	}

	function clearPicker() {
		document.getElementById("flowerPick").selectedIndex = 0;
		document.getElementById("qtyPick").value = "";
	}
	
	function enableCustomer() {
		document.getElementById("customerPick").disabled = false;
	}
	
	</script>
</body>
</html>