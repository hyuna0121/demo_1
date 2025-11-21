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
	<h1>List Page</h1>
	
	<table>
		<thead>
			<tr>
				<th>NUM</th>
				<th>TITLE</th>
				<th>WRITER</th>
				<th>DATE</th>
				<th>HIT</th>
			</tr>
		</thead>
		
		<tbody>
			<c:forEach items="${list}" var="item">
				<tr>
					<td>${item.num}</td> <!-- parameter이름은 DTO의 setter이름과 동일하게, setter/getter 이름은 데이터베이스의 컬럼명과 동일하게 -->
					<td><a href="./detail?num=${item.num}">${item.title}</a></td>
					<td>${item.writer}</td>
					<td>${item.date}</td>
					<td>${item.hit}</td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>