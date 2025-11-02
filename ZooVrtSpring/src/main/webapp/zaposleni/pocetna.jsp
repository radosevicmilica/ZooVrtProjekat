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
	<h2>Dobrodošli na početnu stranicu za zaposlene!</h2>
	<p>Ovo je vaša početna strana. Ovde možete upravljati podacima o životinjama, rasporedima i događajima.</p>

	<div class="link-container">
		<a href="/ZooVrtProjekat/zaposleniKontroler/dodajZivotinju">Dodaj novu životinju</a>
		<a href="/ZooVrtProjekat/zaposleniKontroler/sveZivotinje">Pregled životinja</a>
		<a href="/ZooVrtProjekat/zaposleniKontroler/pretragaZivotinja">Pretraga životinja</a>
		<a href="/ZooVrtProjekat/zaposleniDogadjaj/sviDogadjaji">Pregled edukativnih događaja</a>
		<a href="/ZooVrtProjekat/zaposleniDogadjaj/mojiDogadjaji">Pregled događaja koje sam organizovao</a>
		<a href="/ZooVrtProjekat/zaposleniDogadjaj/dodajDogadjaj">Dodaj novi događaj</a>
		<a href="/ZooVrtProjekat/zaposleniDogadjaj/statistikaDogadjaja">Statistika događaja po zaposlenom</a>
		<a href="/ZooVrtProjekat/zaposleniDogadjaj/statistikaPoMesecu">Statistika događaja po mesecu</a>
	</div>

	<br>
	<a href="/ZooVrtProjekat/odjava/odjava" class="logout">Odjavi se</a>
</body>
</html>
