<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Register Page</h1>
	
	<form action="/user/register" method="post">
		<p><label>아이디 : <input type="text" name="id"></label></p>
		<p><label>비밀번호 : <input type="password" name="pw"></label></p>
		<p><label>이름 : <input type="text" name="name"></label></p>
		<p><label>이메일 : <input type="text" name="email"></label></p>
		<p><label>생년월일 : <input type="date" name="birth"></label></p>
		<button>가입하기</button>
	</form>
</body>
</html>