<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Izbor staništa</title>
<style>
body {
    font-family: Arial;
    background-color: #f9f9ff;
    padding: 20px;
    text-align: center;
}

form {
    margin-top: 20px;
}

select, button {
    padding: 10px;
    font-size: 16px;
    margin: 10px;
    background-color: #9c27b0;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}

select {
    background-color: white; 
    color: #4a148c;
}

button:hover {
    background-color: #7b1fa2; 
}

</style>
</head>
<body>
	<h2>Izaberite stanište</h2>
	<form
		action="/ZooVrtProjekat/posetilacKontroler/prikaziZivotinjePoStanistu"
		method="get">
		<select name="stanisteId" required>
			<c:forEach var="s" items="${stanista}">
				<option value="${s.id}">${s.naziv}(${s.tip})</option>
			</c:forEach>
		</select>
		<button type="submit">Prikaži izvestaj</button>

		<c:if test="${!empty poruka}">
			<p style="color: red;">${poruka}</p>
		</c:if>

	</form>
	
	<a href="nazadNaPocetnu">Nazad na početnu</a>
</body>
</html>
