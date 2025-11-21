<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>${kind} Page</h1>
	
	<form method="post">
		<input type="hidden" name="num" value="${detail.num}">
		<p><label>작성자 : <input type="text" name="writer" value="${detail.writer}"></label></p>
		<p><label>제목 : <input type="text" name="title" value="${detail.title}"></label></p>
		<p><label>내용 : <textarea name="contents">${detail.contents}</textarea></label></p>
		<button type="submit">${kind}</button>
	</form>
</body>
</html>