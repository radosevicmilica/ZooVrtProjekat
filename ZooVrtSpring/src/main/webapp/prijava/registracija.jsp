<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registracija</title>
<style>
body {
	font-family: Arial, sans-serif;
	background: #f9f9ff;
	display: flex;
	flex-direction: column;
	align-items: center;
	justify-content: flex-start;
	height: 100vh;
	margin: 0;
	padding: 20px;
}

h2 {
	margin-bottom: 20px;
	color: #4a148c;
}

form {
	background: white;
	padding: 25px 30px;
	border-radius: 8px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
	width: 320px;
	display: flex;
	flex-direction: column;
}

label {
	margin-bottom: 6px;
	font-weight: 600;
	color: #6a1b9a;
}

input[type="text"], input[type="email"], input[type="password"], select
	{
	padding: 8px 10px;
	margin-bottom: 15px;
	border: 1.5px solid #b39ddb;
	border-radius: 4px;
	font-size: 14px;
	transition: border-color 0.3s;
}

input[type="submit"] {
	background-color: #9c27b0;
	color: white;
	font-weight: bold;
	border: none;
	padding: 10px;
	border-radius: 5px;
	cursor: pointer;
	font-size: 16px;
	transition: background-color 0.3s;
}

input[type="submit"]:hover {
	background-color: #7b1fa2;
}

a {
	margin-top: 15px;
	color: #9c27b0;
	text-decoration: none;
	font-size: 14px;
	align-self: center;
}

a:hover {
	text-decoration: underline;
}

.error {
	background-color: #f8d7da;
	color: #842029;
	padding: 10px 15px;
	border-radius: 5px;
	margin-bottom: 15px;
	font-weight: 600;
	border: 1px solid #f5c2c7;
}
</style>

</head>
<body>
	<h2>Registracija novog korisnika</h2>

	<c:if test="${!empty greska and greska == 'emailPostoji'}">
		<div class="error">Email već postoji. Molimo vas da unesete
			drugi email.</div>
	</c:if>

	<form action="/ZooVrtProjekat/korisnik/registracija" method="post">
		<label for="korisnickoIme">Korisničko ime:</label> 
		<input type="text" id="korisnickoIme" name="korisnickoIme"> 
		<label for="email">Email:</label>
		<input type="text" id="email" name="email"> 
		<label for="lozinka">Lozinka:</label> 
		<input type="text" id="lozinka" name="lozinka">
		<label for="uloga">Uloga:</label> 
		<select name="uloga" id="uloga">
			<option value="">-- Izaberite ulogu --</option>
			<option value="posetilac">Posetilac</option>
			<option value="zaposleni">Zaposleni</option>
		</select> 
		<input type="submit" value="Registruj se">

		<c:if test="${!empty greske}">
			<ul style="color: red; margin-top: 15px;">
				<c:forEach items="${greske}" var="greska">
					<li>${greska.defaultMessage}</li>
				</c:forEach>
			</ul>
		</c:if>
	</form>

	<a href="/ZooVrtProjekat/prijava/login.jsp">Već imate nalog?
		Prijavite se ovde</a>
</body>
</html>
