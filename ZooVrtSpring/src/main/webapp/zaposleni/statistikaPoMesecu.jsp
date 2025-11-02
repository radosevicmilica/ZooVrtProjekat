<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@ page contentType="text/html; charset=UTF-8"%>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
	<!DOCTYPE html>
<html>
<head>
<title>Statistika događaja po mesecu</title>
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
	background-color: #f4e1f8;
}

a {
	color: #8e24aa;
	text-decoration: none;
	font-weight: bold;
}

a:hover {
	text-decoration: underline;
	color: #6a1b9a;
}

.back-link {
	display: block;
	text-align: center;
	margin-top: 30px;
	color: #8e24aa;
	font-weight: bold;
	text-decoration: none;
}

.back-link:hover {
	text-decoration: underline;
	color: #6a1b9a;
}

</style>
</style>
</head>
<body>
	<h2>Broj edukativnih događaja po mesecu</h2>

	<table>
		<thead>
			<tr>
				<th>Mesec</th>
				<th>Broj događaja</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="s" items="${statistika}">
				<tr>
				<%-- Biramo naziv meseca na osnovu vrednosti s[0] (1-12) --%>
					<td><c:choose>
							<c:when test="${s[0] == 1}">Januar</c:when>
							<c:when test="${s[0] == 2}">Februar</c:when>
							<c:when test="${s[0] == 3}">Mart</c:when>
							<c:when test="${s[0] == 4}">April</c:when>
							<c:when test="${s[0] == 5}">Maj</c:when>
							<c:when test="${s[0] == 6}">Jun</c:when>
							<c:when test="${s[0] == 7}">Jul</c:when>
							<c:when test="${s[0] == 8}">Avgust</c:when>
							<c:when test="${s[0] == 9}">Septembar</c:when>
							<c:when test="${s[0] == 10}">Oktobar</c:when>
							<c:when test="${s[0] == 11}">Novembar</c:when>
							<c:when test="${s[0] == 12}">Decembar</c:when>
							<c:otherwise>Nepoznat mesec</c:otherwise>
						</c:choose></td>
					<td>${s[1]}</td>
				</tr>
			</c:forEach>
		</tbody>
	</table>

	<a href="nazadNaPocetnu" class="back-link">Nazad na početnu
		stranicu</a>
</body>
</html>

</body>
</html>