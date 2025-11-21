<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>로그인</title>
</head>
<body>
	<h1>Login Page</h1>
	
	<form action="/user/login" method="post">
		<p><label>아이디 : <input type="text" name="id"></label></p>
		<p><label>비밀번호 : <input type="password" name="pw"></label></p>
		<button type="submit">로그인</button>
	</form>
</body>
</html>