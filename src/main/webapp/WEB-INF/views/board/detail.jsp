<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Board Detail Page...</h1>
	<table>
		<tr>
			<th>no.</th>
			<td>${board.bno }</td>
		</tr>
		<tr>
			<th>title</th>
			<td>${board.title }</td>
		</tr>
		<tr>
			<th>writer</th>
			<td>${board.writer }</td>
		</tr>
		<tr>
			<th>content</th>
			<td>${board.content }</td>
		</tr>
		<tr>
			<th>regdate</th>
			<td>${board.regdate }</td>
		</tr>
	</table>
	<a href="/board/modify?bno=${board.bno }">modify</a>
	<a href="">delete</a>
	<a href="/">index</a>
</body>
</html>