<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>상품 목록</title>
</head>
<body>
	<table border="1">
		<tr>
			<th>상품 번호</th>
			<th>상품명</th>
			<th>가격</th>
			<th>판매자</th>
			<th>제작 시간</th>
		</tr>
		<c:forEach var="product" items="${products}">
			<tr>
				<td>${product.id}</td>
				<td>
					<a href="/ncs/read.product?id=${product.id}">
						${product.productName}	
					</a>
				</td>
				<td>${product.productPrice}</td>
				<td>${product.productSeller}</td>
				<td>${product.productCreateAt}</td>
			</tr>
   		</c:forEach>
	</table>
</body>
</html>