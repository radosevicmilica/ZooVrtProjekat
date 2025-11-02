<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<title>Edukativni Događaji</title>
<style>
body {
	font-family: sans-serif;
	background-color: #f9f9ff;
	padding: 20px;
}

h2 {
	text-align: center;
	color: #4a148c;
}

form {
	max-width: 600px;
	margin: 0 auto;
	background-color: #fff;
	padding: 20px;
	box-shadow: 0 0 5px rgba(0, 0, 0, 0.1);
	border-radius: 5px;
}

input[type="radio"] {
	margin-right: 10px;
}

p {
	margin: 5px 0 15px 0;
	color: #6a1b9a;
}

button {
	background-color: #9c27b0;
	color: white;
	border: none;
	padding: 10px 20px;
	font-size: 14px;
	cursor: pointer;
	border-radius: 5px;
	display: block;
	margin: 20px auto 0 auto;
	transition: background-color 0.3s;
}

button:hover {
	background-color: #7b1fa2;/
}

a {
	display: block;
	text-align: center;
	margin-top: 20px;
	text-decoration: none;
	color: #9c27b0;
	font-weight: bold;
}

a:hover {
	text-decoration: underline;
	color: #7b1fa2;
}

.rezultat {
	text-align: center;
	color: green;
	margin-bottom: 20px;
}

</style>
</head>
<body>

	<h2>Dostupni edukativni događaji</h2>

	<c:if test="${!empty rezultat}">
		<p class="rezultat">${rezultat}</p>
	</c:if>

	<form action="prijava" method="post">
		<c:forEach items="${dogadjaji}" var="d">
			<label>
				<input type="radio" name="dogadjajId" value="${d.id}" required>
				<strong>${d.naziv}</strong>
			</label>
			<p>${d.opis}</p>
			<p><strong>Datum:</strong> ${d.datumOdrzavanja}</p>
			<hr>
		</c:forEach>

		<button type="submit">Prijavi se</button>
	</form>

	<a href="nazadNaPocetnu">Nazad na početnu</a>

</body>
</html>
