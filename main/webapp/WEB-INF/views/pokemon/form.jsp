<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Pokemon Add</title>
</head>
<body>
	<h1>Pokemon ${type}</h1>
	
	<c:if test="${type eq 'Add'}">
		<a href="./list">취소하기</a>
	</c:if>
	<c:if test="${type eq 'Update'}">
		<a href="./detail?num=${pokemon.num}">취소하기</a>
	</c:if>
	
	<form action="" method="post">
		<c:if test="${type eq 'Add'}">
			<p><label>도감번호 : <input type="text" name="num" value="${pokemon.num}"></label></p>
			<p><label>이름 : <input type="text" name="name" value="${pokemon.name}"></label></p>
		</c:if>
		<c:if test="${type eq 'Update'}">
			<p><label>도감번호 : <input type="text" name="num" value="${pokemon.num}" readonly></label></p>
			<p><label>이름 : <input type="text" name="name" value="${pokemon.name}" readonly></label></p>
		</c:if>
		<p><label>타입 : <input type="text" name="type" value="${pokemon.type}"></label></p>
		<p><label> 설명: <textarea name="content">${pokemon.content}</textarea></label></p>
		<p><label>주요스킬: <input type="text" name="skill" value="${pokemon.skill}"></label></p>
		<p><label>몸무게 : <input type="text" name="weight" value="${pokemon.weight}"></label></p>
		<button type="submit">${type}</button>
	</form>
</body>
</html>