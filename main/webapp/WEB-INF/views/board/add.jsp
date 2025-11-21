<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Add Page</h1>
	
	<form method="post"> <!-- action을 작성하지 않으면 현재 요청된 url 주소가 들어감 -->
		<p><label>작성자 : <input type="text" name="writer"></label></p>
		<p><label>제목 : <input type="text" name="title"></label></p>
		<p><label>내용 : <textarea name="contents"></textarea></label></p>
		<button type="submit">추가하기</button>
	</form>
</body>
</html>