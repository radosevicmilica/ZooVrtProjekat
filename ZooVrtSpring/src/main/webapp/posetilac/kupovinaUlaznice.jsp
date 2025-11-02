<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Kupovina ulaznice</title>
<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f9f9ff;
	padding: 20px;
}

h2 {
	color: #4a148c; 
}

form {
	background: #fff;
	padding: 20px;
	border-radius: 8px;
	width: 350px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

label {
	display: block;
	margin-top: 10px;
	font-weight: bold;
	color: #6a1b9a;
}

input, select {
	width: 100%;
	padding: 8px;
	margin-top: 4px;
	border: 1px solid #ccc;
	border-radius: 4px;
	font-family: inherit;
	transition: border-color 0.3s;
}

input:focus,
select:focus {
	border-color: #9c27b0;
	outline: none;
}

input[type="submit"] {
	margin-top: 15px;
	background-color: #9c27b0;
	color: white;
	padding: 10px;
	border: none;
	width: 100%;
	border-radius: 5px;
	font-weight: bold;
	cursor: pointer;
	transition: background-color 0.3s;
}

input[type="submit"]:hover {
	background-color: #7b1fa2;
}

a {
	display: inline-block;
	margin-top: 15px;
	color: #9c27b0;
	text-decoration: none;
}

a:hover {
	text-decoration: underline;
}

p {
	margin-top: 20px;
	font-weight: bold;
	color: green;
}

ul {
	margin-top: 15px;
	padding-left: 20px;
	color: red;
}

</style>
</head>
<body>

	<h2>Kupovina ulaznice</h2>

	<form action="/ZooVrtProjekat/posetilacKontroler/kupiUlaznicu" method="post">
		<label>Tip ulaznice:</label> 
		<select name="tip">
			<option value="">-- Izaberite tip ulaznice --</option>
			<c:forEach var="tip" items="${tipoviUlaznica}">
				<option value="${tip}" 
					<c:if test="${ulaznicaDTO.tip == tip}">selected</c:if>>${tip}
				</option>
			</c:forEach>
		</select> 
		<label>Datum kupovine:</label> 
		<input type="date" name="datumKupovine"> 
		<input type="submit" value="Kupi ulaznicu">
	</form>

	<c:if test="${!empty poruka}">
		<p>
			${poruka} <br> Tip: ${ulaznicaDTO.tip}, Cena: ${ulaznicaDTO.cena}, Hvala na poverenju. Vidimo se!
		</p>
	</c:if>

	<c:if test="${!empty greske}">
		<ul>
			<c:forEach var="greska" items="${greske}">
				<li>${greska.defaultMessage}</li>
			</c:forEach>
		</ul>
	</c:if>

	<a href="nazadNaPocetnu">Nazad na početnu</a>

</body>
</html>
