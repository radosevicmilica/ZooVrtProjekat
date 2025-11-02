<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dodaj novi događaj</title>
<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f4f6f8;
	padding: 20px;
}

h2 {
	color: #6a1b9a;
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

input, textarea, select {
	width: 100%;
	padding: 8px;
	margin-top: 4px;
	border: 1px solid #ccc;
	border-radius: 4px;
	font-family: inherit;
}

textarea {
	resize: vertical;
	min-height: 80px;
}

input[type="submit"] {
	margin-top: 15px;
	background-color: #8e24aa;
	color: white;
	padding: 10px;
	border: none;
	width: 100%;
	border-radius: 5px;
	font-weight: bold;
	cursor: pointer;
}

input[type="submit"]:hover {
	background-color: #6a1b9a;
}

ul {
	color: red;
	margin-top: 10px;
}

a {
	display: inline-block;
	margin-top: 15px;
	color: #8e24aa;
	text-decoration: none;
}

a:hover {
	text-decoration: underline;
	color: #6a1b9a;
}

</style>
</head>
<body>

	<h2>Dodaj novi edukativni događaj</h2>

	<form action="/ZooVrtProjekat/zaposleniDogadjaj/sacuvajDogadjaj" method="post">
		<label>Naziv događaja:</label> <input type="text" name="naziv"
			required> <label>Opis:</label>
		<textarea name="opis" required></textarea>

		<label>Datum održavanja:</label> <input type="date"
			name="datumOdrzavanja" required> <label>Kapacitet:</label> <input
			type="number" name="kapacitet" required> <input type="submit"
			value="Sačuvaj">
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

	<a href="mojiDogadjaji">Nazad na moje događaje</a>

</body>
</html>
