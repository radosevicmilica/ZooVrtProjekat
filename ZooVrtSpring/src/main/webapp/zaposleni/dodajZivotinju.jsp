<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dodavanje životinje</title>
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

button {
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

button:hover {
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

	<h2>Dodavanje nove životinje</h2>

	<p>
		<strong>Napomena:</strong> Ako niste uneli hranu ili stanište, to
		možete učiniti <a href="/ZooVrtProjekat/zaposleniKontroler/dodajHranu">ovde</a>
		za hranu i <a href="/ZooVrtProjekat/zaposleniKontroler/dodajStaniste">ovde</a>
		za stanište.
	</p>

	<form action="/ZooVrtProjekat/zaposleniKontroler/dodajZivotinju"
		method="post">
		<label>Ime:</label> <input type="text" name="ime"> <label>Starost:</label>
		<input type="number" name="starost"> <label>Vrsta:</label> <input
			type="text" name="vrsta"> <label>Stanište:</label> <select
			name="stanisteId">
			<c:forEach items="${stanista}" var="s">
				<option value="${s.id}">${s.naziv}</option>
			</c:forEach>
		</select> <label>Hrana:</label> <select name="hranaId">
			<c:forEach items="${hrane}" var="h">
				<option value="${h.id}">${h.naziv}</option>
			</c:forEach>
		</select>

		<button type="submit">Dodaj</button>
	</form>

	<c:if test="${!empty greske}">
		<ul>
			<c:forEach items="${greske}" var="greska">
				<li>${greska.defaultMessage}</li>
			</c:forEach>
		</ul>
	</c:if>

	<c:if test="${!empty poruka}">
		<p style="color: green;">${poruka}</p>
	</c:if>

	<a href="nazadNaPocetnu">Nazad na početnu</a>

</body>
</html>
