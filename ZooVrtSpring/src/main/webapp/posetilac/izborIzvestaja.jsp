<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Izbor izveštaja</title>
<style>
body {
    font-family: Arial;
    background-color: #f9f9ff;
    text-align: center;
    padding: 40px;
}

h2 {
    color: #4a148c;
}

.btn-container a {
    display: inline-block;
    margin: 10px;
    padding: 12px 24px;
    background-color: #9c27b0;
    color: white;
    text-decoration: none;
    border-radius: 5px;
}

.btn-container a:hover {
    background-color: #7b1fa2;
}

</style>
</head>
<body>
	<h2>Pregledaj životinje po:</h2>
	<div class="btn-container">
		<a href="/ZooVrtProjekat/posetilacKontroler/filtrirajPoStanistuForma">Staništu</a>
		<a href="/ZooVrtProjekat/posetilacKontroler/filtrirajPoHraniForma">Hrani</a>
	</div>
	
	<a href="nazadNaPocetnu">Nazad na početnu</a>
</body>
</html>