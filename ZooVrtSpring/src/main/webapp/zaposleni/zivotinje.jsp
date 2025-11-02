<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<title>Pregled životinja</title>
<style>
	body {
		font-family: sans-serif;
		background-color: #f4f4f4;
		padding: 20px;
	}

	h2 {
		text-align: center;
		color: #4a148c;
	}

	table {
		width: 90%;
		margin: 20px auto;
		border-collapse: collapse;
		background: #fff;
		border-radius: 5px;
		box-shadow: 0 0 5px rgba(0,0,0,0.1);
	}

	th, td {
		border: 1px solid #ddd;
		padding: 12px 15px;
		text-align: left;
		color: #444;
	}

	th {
		background-color: #f3e5f5;
		color: #2c3e50;
	}

	tr:hover {
		background-color: #f1e4f8;
	}

	a {
		color: #6a1b9a;
		text-decoration: none;
		font-weight: bold;
	}

	a:hover {
		text-decoration: underline;
		display: inline-block;
		color: #4a148c;
	}

	.error {
		color: red;
		text-align: center;
		margin-top: 20px;
	}

</style>
</head>
<body>

	<h2>Lista svih životinja</h2>

	<c:if test="${!empty zivotinje}">
		<table>
			<tr>
				<th>Ime</th>
				<th>Starost</th>
				<th>Vrsta</th>
				<th>Stanište</th>
				<th>Hrana</th>
				<th>Izmena</th>
			</tr>
			<c:forEach items="${zivotinje}" var="z">
				<tr>
					<td>${z.ime}</td>
					<td>${z.starost}</td>
					<td>${z.vrsta}</td>
					<td><c:out value="${z.staniste != null ? z.staniste.naziv : 'Nema podataka'}"/></td>
					<td><c:out value="${z.hrana != null ? z.hrana.naziv : 'Nema podataka'}"/></td>
					<td><a href="izmeniZivotinju?id=${z.id}">Izmeni</a></td>
				</tr>
			</c:forEach>
		</table>
	</c:if>

	<c:if test="${!empty greska}">
		<p class="error">${greska}</p>
	</c:if>

	<a href="nazadNaPocetnu" style="display:block; text-align:center;">Nazad na početnu</a>

</body>
</html>
