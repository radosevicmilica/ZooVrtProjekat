<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<title>Moji Edukativni Događaji</title>
<style>
body {
	font-family: sans-serif;
	background-color: #f4f4f4;
	padding: 20px;
}

h2 {
	text-align: center;
	color: #6a1b9a;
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

.btn {
	padding: 5px 10px;
	text-decoration: none;
	color: white;
	border-radius: 5px;
	font-weight: bold;
	margin-right: 5px;
}

.edit {
	background-color: #8e24aa;
}

.edit:hover {
	background-color: #6a1b9a;
}

.delete {
	background-color: #ab47bc;
}

.delete:hover {
	background-color: #7b1fa2;
}

.no-events {
	color: #c0392b;
	font-weight: bold;
	text-align: center;
	margin-top: 30px;
}

.back-link {
	display: block;
	text-align: center;
	margin-top: 30px;
	color: #6a1b9a;
	font-weight: bold;
	text-decoration: none;
}

.back-link:hover {
	text-decoration: underline;
	color: #4a148c;
}

</style>
</head>
<body>

	<h2>Pregled vaših edukativnih događaja</h2>

	<c:if test="${empty mojiDogadjaji}">
		<p class="no-events">Nema dostupnih događaja.</p>
	</c:if>

	<c:if test="${!empty mojiDogadjaji}">
		<table>
			<thead>
				<tr>
					<th>ID</th>
					<th>Naziv</th>
					<th>Opis</th>
					<th>Datum</th>
					<th>Kapacitet</th>
					<th>Akcije</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${mojiDogadjaji}" var="d">
					<tr>
						<td>${d.id}</td>
						<td>${d.naziv}</td>
						<td>${d.opis}</td>
						<td>${d.datumOdrzavanja}</td>
						<td>${d.kapacitet}</td>
						<td>
							<a href="izmeniDogadjaj?id=${d.id}" class="btn edit">Izmeni</a>
							<a href="obrisiDogadjaj?id=${d.id}" class="btn delete" onclick="return confirm('Da li ste sigurni?');">Obriši</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</c:if>

	<a href="nazadNaPocetnu" class="back-link">Nazad na početnu stranicu</a>

</body>
</html>
