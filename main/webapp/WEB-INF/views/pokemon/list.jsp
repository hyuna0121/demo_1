<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Pokemon List</title>
</head>
<body>
	<h1>Pokemon List</h1>
	
	<a href="./add">추가하기</a>
	
	<div style="display: flex; justify-content: space-around; flex-wrap: nowrap;">
		<c:forEach items="${pokemonList}" var="pokemon">
			<a href="/pokemon/detail?num=${pokemon.num}">
				<div>
					<h3>No.${pokemon.num} </h3>
					<h3>${pokemon.name}</h3>
					<h3>${pokemon.type}</h3>
				</div>
			</a>
		</c:forEach>
	</div>
</body>
</html>