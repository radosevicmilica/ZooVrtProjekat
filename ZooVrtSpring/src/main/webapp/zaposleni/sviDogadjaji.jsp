<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Svi edukativni događaji</title>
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
	box-shadow: 0 0 5px rgba(0, 0, 0, 0.1);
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
	color: #4a148c;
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

	<h2>Pregled svih edukativnih događaja</h2>

	<table>
		<thead>
			<tr>
				<th>ID</th>
				<th>Naziv</th>
				<th>Opis</th>
				<th>Datum</th>
				<th>Zaposleni</th>
				<th>Izveštaj</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach items="${dogadjaji}" var="d">
				<tr>
					<td>${d.id}</td>
					<td>${d.naziv}</td>
					<td>${d.opis}</td>
					<td>${d.datumOdrzavanja}</td>
					<td>${d.korisnik.korisnickoIme}</td>
					<td><a href="preuzmiIzvestaj?id=${d.id}" target="_blank">Preuzmi
							PDF</a></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>

	<a href="nazadNaPocetnu" class="back-link">Nazad na početnu
		stranicu</a>

</body>
</html>
