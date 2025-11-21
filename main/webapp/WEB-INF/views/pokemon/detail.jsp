<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Pokemon Detail</title>
</head>
<body>
	<h1>Pokemon Detail</h1>
	
	<div>
		<h3>No.${pokemon.num} </h3>
		<h3>${pokemon.name}</h3>
		<h3>타입 : ${pokemon.type}</h3>
		<h3>주요스킬 : ${pokemon.skill}</h3>
		<h3>${pokemon.weight}</h3>
		<h3>${pokemon.content}</h3>
	</div>
	
	<div>
		<form id="form" action="./delete" method="post">
			<input type="hidden" name="num" value="${pokemon.num}">
		</form>
		<button id="update">UPDATE</button>
		<button id="delete">DELETE</button>
	</div>
	
	<a href="./list">돌아가기</a>
	
	<script type="text/javascript">
		const updateBtn = document.getElementById("update");
		const deleteBtn = document.getElementById("delete");
		const form = document.getElementById("form");
		
		updateBtn.addEventListener('click', () => {
			form.setAttribute("action", "./update");
			form.method = "get";
			form.submit();
		});
		
		deleteBtn.addEventListener('click', () => {
			let answer = confirm("정말 삭제하시겠습니까?");
			if (answer) {
				form.submit();
			}
		});
	</script>
</body>
</html>