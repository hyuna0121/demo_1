<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Detail Page</h1>
	<h3>제목 :  ${detail.title}</h3>
	<h3>작성자 : ${detail.writer}</h3>
	<textarea readonly="readonly">${detail.contents}</textarea>
	
	<div>
		<form action="./delete" method="post" id="frm">
			<input type="hidden" name="num" value="${detail.num}">
		</form>
		<button type="submit" id="update">UPDATE</button>
		<button type="submit" id="delete">DELETE</button>
	</div>
	
	<script type="text/javascript">
		const deleteBtn = document.getElementById("delete");
		const form = document.getElementById("frm");
		const updateBtn = document.getElementById("update");
		
		deleteBtn.addEventListener('click', () => {
			let check = confirm('정말 삭제하시겠습니까?');
			if (check) {
				form.submit();
			}
		});
		
		updateBtn.addEventListener('click', () => {
			form.setAttribute("action", "./update");
			form.method = "get";
			form.submit();			
		});
	</script>
</body>
</html>