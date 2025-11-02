<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dodaj novu hranu</title>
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
	color: #4a148c; 
}

input, select {
	width: 100%;
	padding: 8px;
	margin-top: 4px;
	border: 1px solid #ccc;
	border-radius: 4px;
}

input[type="submit"] {
	margin-top: 15px;
	background-color: #6a1b9a;
	color: white;
	padding: 10px;
	border: none;
	width: 100%;
	border-radius: 5px;
	font-weight: bold;
	cursor: pointer;
}

input[type="submit"]:hover {
	background-color: #4a148c;
}

ul {
	color: red;
	margin-top: 10px;
}

a {
	display: inline-block;
	margin-top: 15px;
	color: #6a1b9a; 
	text-decoration: none;
}

a:hover {
	text-decoration: underline;
	color: #4a148c;
}

</style>
</head>
<body>

	<h2>Unesite novu hranu</h2>

	<form action="/ZooVrtProjekat/zaposleniKontroler/dodajHranu"
		method="post">
		<label>Naziv hrane:</label> <input type="text" id="naziv" name="naziv">

		<label>Količina (u kg):</label> <input type="number" id="kolicina"
			name="kolicina"> <label>Tip hrane:</label> <select id="tip"
			name="tip">
			<option value="MESO">Meso</option>
			<option value="BILJKE">Biljke</option>
			<option value="RIBA">Riba</option>
			<option value="OSTALO">Ostalo</option>
		</select> <input type="submit" value="Dodaj hranu">
	</form>

	<c:if test="${!empty poruka}">
		<p style="color: green;">${poruka}</p>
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
