<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Početna stranica</title>
<style>
    body {
        font-family: Arial, sans-serif;
        text-align: center;
        background-color: #f3e5f5;
    }
    h2 {
        color: #4a148c;
    }
    p {
        color: #555;
    }
    .link-container {
        margin-top: 20px;
    }
    .link-container a {
        display: inline-block;
        background: #9c27b0;
        color: white;
        text-decoration: none;
        padding: 10px 20px;
        margin: 5px;
        border-radius: 5px;
        box-shadow: 2px 2px 5px rgba(0, 0, 0, 0.2);
    }
    .link-container a:hover {
        background: #7b1fa2;
    }
</style>
</head>
<body>
	<h2>Dobrodošli na početnu stranicu za posetioce!</h2>
	<p>Ovde možete kupiti ulaznice, rezervisati termine i saznati više o našem Zoo vrtu.</p>

	<div class="link-container">
		<a href="/ZooVrtProjekat/posetilacKontroler/kupiUlaznicu">Kupovina ulaznice</a>
		<a href="/ZooVrtProjekat/posetilacKontroler/prikaziKupljeneUlaznice">Prikaz kupljenih ulaznica</a>
		<a href="/ZooVrtProjekat/posetilacKontroler/prikazi">Prijava na edukativni događaj</a>
		<a href="/ZooVrtProjekat/posetilacKontroler/prikaziPrijavljeneDogadjaje">Prikaz događaja na koje sam prijavljen</a>
		<a href="/ZooVrtProjekat/posetilacKontroler/izborIzvestaja">Enciklopedija životinja</a>
	</div>

	<br>
	<a href="/ZooVrtProjekat/odjava/odjava" class="logout">Odjavi se</a>
</body>
</html>
