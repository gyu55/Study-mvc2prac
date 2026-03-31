<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>상품 추가</title>
</head>
<body>
	<h1>상품 추가</h1>
	<form action="/ncs/write-ok.product" method="product">
		<div>
			<span>상품명: </span>
			<input name="productName" />
		</div>
		<div>
			<span>가격: </span>
			<input name="productPrice" />
		</div>
		<div>
			<span>판매자: </span>
			<input name="productSeller" />
		</div>
		<button>상품등록</button>
	</form>
</body>
</html>