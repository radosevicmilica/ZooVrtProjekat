<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Izmena životinje</title>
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

<h2>Izmeni podatke o životinji</h2>

<form action="sacuvajIzmene" method="post">
  <input type="hidden" name="id" value="${zivotinja.id}">

  <label>Ime:</label>
  <input type="text" name="ime" value="${zivotinja.ime}" required>

  <label>Starost:</label>
  <input type="number" name="starost" value="${zivotinja.starost}" required>

  <label>Vrsta:</label>
  <input type="text" name="vrsta" value="${zivotinja.vrsta}" required>

  <input type="submit" value="Sačuvaj izmene">
</form>

<a href="sveZivotinje">Povratak na listu životinja</a>

</body>
</html>
