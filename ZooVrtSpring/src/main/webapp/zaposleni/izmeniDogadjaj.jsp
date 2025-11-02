<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Izmeni edukativni događaj</title>
<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f9f9ff;
    padding: 20px;
    text-align: center;
}

h2 {
    color: #6a1b9a; 
}

form {
    background: #fff;
    padding: 20px;
    border-radius: 8px;
    width: 350px;
    margin: 0 auto;
    box-shadow: 0 0 10px rgba(0,0,0,0.1);
    text-align: left;
}

label {
    display: block;
    margin-top: 10px;
    font-weight: bold;
    color: #6a1b9a; 
}

input[type="text"],
input[type="number"],
select {
    width: 100%;
    padding: 8px;
    margin-top: 4px;
    border: 1px solid #ccc;
    border-radius: 4px;
    font-family: inherit;
}

input[type="submit"],
button {
    margin-top: 15px;
    background-color: #6a1b9a; 
    color: white;
    padding: 10px;
    border: none;
    width: 100%;
    border-radius: 5px;
    font-weight: bold;
    cursor: pointer;
}

input[type="submit"]:hover,
button:hover {
    background-color: #4a148c;
}

a {
    display: block;
    margin-top: 20px;
    color: #6a1b9a; 
    font-weight: bold;
    text-decoration: none;
}

a:hover {
    color: #4a148c;
    text-decoration: underline;
}

ul {
    color: red;
    margin-top: 10px;
    text-align: left;
}

</style>
</head>
<body>

	<h2>Izmena događaja</h2>

	<form action="/ZooVrtProjekat/zaposleniDogadjaj/sacuvajIzmene" method="post">
		<input type="hidden" name="id" value="${dogadjaj.id}"> 
		<input type="hidden" name="korisnikId" value="${dogadjaj.korisnik.id}">

		<label>Naziv:</label> 
		<input type="text" name="naziv" value="${dogadjaj.naziv}"> 
		<label>Opis:</label> 
		<input type="text" name="opis" value="${dogadjaj.opis}"> 
		<label>Datum:</label>
		<input type="date" name="datumOdrzavanja" value="${dogadjaj.datumOdrzavanja}"> 
		<label>Kapacitet:</label>
		<input type="number" name="kapacitet" value="${dogadjaj.kapacitet}">

		<button type="submit">Sačuvaj izmene</button>
	</form>

	<a href="mojiDogadjaji">Nazad</a>

</body>
</html>
