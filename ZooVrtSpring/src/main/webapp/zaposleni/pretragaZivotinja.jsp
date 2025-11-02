<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Pretraga životinja</title>
<style>
	body {
    font-family: sans-serif;
    background-color: #f4f4f4;
    padding: 20px;
}

h2, h3 {
    text-align: center;
    color: #6a1b9a;
    margin-bottom: 20px;
}

form {
    width: 400px;
    margin: 0 auto 30px auto;
    background: #fff;
    padding: 20px;
    border-radius: 8px;
    box-shadow: 0 0 8px rgba(0,0,0,0.1);
}

label {
    display: inline-block;
    width: 80px;
    font-weight: bold;
    color: #6a1b9a;
}

select {
    width: 250px;
    padding: 5px;
    margin-bottom: 15px;
    border: 1px solid #ccc;
    border-radius: 4px;
}

button {
    display: block;
    width: 100%;
    background-color: #6a1b9a;
    color: white;
    border: none;
    padding: 10px;
    font-size: 16px;
    border-radius: 5px;
    cursor: pointer;
    transition: background-color 0.3s ease;
}

button:hover {
    background-color: #4a148c;
}

table {
    width: 90%;
    margin: 0 auto 30px auto;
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
    font-weight: bold;
    text-decoration: none;
}

a:hover {
    text-decoration: underline;
    color: #4a148c;
}

p {
    text-align: center;
    font-weight: bold;
    color: #6a1b9a;
}

p.error {
    color: red;
}
p.poruka{
	color: green;
}

.back-link {
    display: block;
    text-align: center;
    margin-top: 20px;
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

	<h2>Pretraga životinja</h2>

	<form action="/ZooVrtProjekat/zaposleniKontroler/pretragaZivotinja" method="post">
		<label for="stanisteId">Staniste:</label> 
		<select name="stanisteId" id="stanisteId">
			<c:forEach items="${stanista}" var="s">
				<option value="${s.id}">${s.naziv}</option>
			</c:forEach>
		</select> <br>

		<label for="hranaId">Hrana:</label> 
		<select name="hranaId" id="hranaId">
			<c:forEach items="${hrane}" var="h">
				<option value="${h.id}">${h.naziv}</option>
			</c:forEach>
		</select> <br>

		<button type="submit">Pretraži</button>
	</form>

	<c:if test="${!empty rezultat}">
		<h3>Rezultati pretrage:</h3>
		<table>
			<tr>
				<th>Ime</th>
				<th>Vrsta</th>
				<th>Starost</th>
				<th>Staniste</th>
				<th>Hrana</th>
				<th>Obriši</th>
			</tr>
			<c:forEach items="${rezultat}" var="z" >
				<tr>
					<td>${z.ime}</td>
					<td>${z.vrsta}</td>
					<td>${z.starost}</td>
					<td>${z.staniste.naziv}</td>
					<td>${z.hrana.naziv}</td>
					<td>
						<a href="/ZooVrtProjekat/zaposleniKontroler/obrisiZivotinju?id=${z.id}"
						   onclick="return confirm('Da li ste sigurni da želite da obrišete ovu životinju?');">Obriši</a>
					</td>
				</tr>
			</c:forEach>
		</table>
	</c:if>

	<c:if test="${empty rezultat}">
		<p class="error">Nema rezultata za zadate kriterijume.</p>
	</c:if>

	<c:if test="${!empty poruka}">
		<p class="poruka">${poruka}</p>
	</c:if>

	<a href="nazadNaPocetnu" class="back-link">Nazad na početnu</a>

</body>
</html>
