<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Moje kupljene ulaznice</title>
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

table {
	width: 100%;
	max-width: 700px;
	margin: 20px auto;
	border-collapse: collapse;
	background: #fff;
	box-shadow: 0 0 5px rgba(0, 0, 0, 0.1);
}

th, td {
	border: 1px solid #ddd;
	padding: 10px;
	text-align: center;
	font-size: 14px;
}

th {
	background: #f3e5f5;
	color: #4a148c;
}

a {
	color: #9c27b0;
	text-decoration: none;
	font-weight: bold;
}

a:hover {
	text-decoration: underline;
	color: #7b1fa2;
}

p {
	text-align: center;
	color: #6a1b9a;
}

.stampaj-link {
	color: #7b1fa2; 
}

.center-link {
	display: block;
	text-align: center;
	margin-top: 20px;
}

</style>
</head>
<body>

	<h2>Moje kupljene ulaznice</h2>

	<c:if test="${empty ulaznice}">
		<p>Nemate kupljenih ulaznica.</p>
	</c:if>

	<c:if test="${!empty ulaznice}">
		<table>
			<tr>
				<th>Tip ulaznice</th>
				<th>Cena (RSD)</th>
				<th>Datum kupovine</th>
				<th>Štampa</th>
			</tr>
			<c:forEach var="ulaznica" items="${ulaznice}">
				<tr>
					<td>${ulaznica.tip}</td>
					<td>${ulaznica.cena}</td>
					<td>${ulaznica.datumKupovine}</td>
					<td>
						<a class="stampaj-link" href="stampajUlaznicu?id=${ulaznica.id}" target="_blank">Štampaj</a>
					</td>
				</tr>
			</c:forEach>
		</table>
	</c:if>

	<a href="nazadNaPocetnu" class="center-link">Nazad na početnu</a>


</body>
</html>
