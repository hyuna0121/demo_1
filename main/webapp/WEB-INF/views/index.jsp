<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Index Page</h1>
	
	<%-- <c:if test="${user == null}"> --%>
	<c:if test="${empty user}">
		<div>
			<a href="/user/login">Login</a>
			<a href="/user/register">Register</a>
		</div>
	</c:if>
	
	<%-- <c:if test="${user != null}"> --%>
	<c:if test="${not empty user}">
		<div>
			<a href="/user/logout">Logout</a>
			<a href="#">MyPage</a>
		</div>
	</c:if>
	
	<div>
		<a href="/board/add">Board Add</a>
		<a href="/board/list">Board List</a>
		<a href="/board/detail">Board Detail</a>
	</div>
</body>
</html>