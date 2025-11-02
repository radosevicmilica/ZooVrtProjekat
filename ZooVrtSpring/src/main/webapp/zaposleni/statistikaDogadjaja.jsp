<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Statistika događaja po zaposlenom</title>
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

</head>
<body>
    <h2>Broj edukativnih događaja po zaposlenom</h2>

    <table>
        <thead>
            <tr>
                <th>Zaposleni (Organizator)</th>
                <th>Broj događaja</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="s" items="${statistika}">
                <tr>
                    <td>${s[0]}</td>
                    <td>${s[1]}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    <a href="nazadNaPocetnu" class="back-link">Nazad na početnu
		stranicu</a>
</body>
</html>
