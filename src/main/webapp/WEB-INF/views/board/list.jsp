<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Board List Page...</h1>
	
	<table>
		<tr>
			<th>no.</th>
			<th>title</th>
			<th>writer</th>
			<th>moddate</th>
		</tr>
		
		<c:forEach items="${list }" var="b">
			<tr>
				<td>${b.bno }</td>
				<td><a href="/board/detail?bno=${b.bno }">${b.title }</a></td>
				<td>${b.writer }</td>
				<td>${b.moddate }</td>
			</tr>
		</c:forEach>
	</table>
	<a href="/">index</a>
</body>
</html>