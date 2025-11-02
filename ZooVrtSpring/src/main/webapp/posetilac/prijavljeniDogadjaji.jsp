<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Vaši prijavljeni događaji</title>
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

ul {
	list-style: none;
	padding: 0;
	max-width: 600px;
	margin: 20px auto;
	background: #fff;
	border-radius: 5px;
	box-shadow: 0 0 5px rgba(0, 0, 0, 0.1);
}

li {
	padding: 15px;
	border-bottom: 1px solid #eee;
	color: #6a1b9a;
}

li:last-child {
	border-bottom: none;
}

p {
	text-align: center;
	color: #4a148c;
	margin-top: 30px;
}

a {
	display: block;
	text-align: center;
	margin-top: 20px;
	text-decoration: none;
	color: #9c27b0;
	font-weight: bold;
}

a:hover {
	text-decoration: underline;
	color: #7b1fa2;
}

input[type=submit] {
	margin-left: 10px;
	background-color: #f44336;
	color: white;
	border: none;
	padding: 5px 10px;
	cursor: pointer;
	border-radius: 3px;
}

input[type=submit]:hover {
	background-color: #d32f2f;
}
</style>
</head>
<body>

	<h2>Vaši prijavljeni događaji</h2>

	<c:if test="${!empty prijavljeniDogadjaji}">
		<ul>
			<c:forEach items="${prijavljeniDogadjaji}" var="d">
				<li>${d.naziv}– ${d.datumOdrzavanja}
					<form action="odjava" method="post" style="display: inline;">
						<input type="hidden" name="dogadjajId" value="${d.id}" /> <input
							type="submit" value="Odjavi se" />
					</form>
				</li>
			</c:forEach>

		</ul>
	</c:if>

	<c:if test="${empty prijavljeniDogadjaji}">
		<p>Nemate prijavljenih događaja.</p>
	</c:if>

	<c:if test="${!empty rezultat}">
		<p style="color: green; text-align: center;">${rezultat}</p>
	</c:if>


	<a href="nazadNaPocetnu">Nazad na početnu</a>

</body>
</html>
