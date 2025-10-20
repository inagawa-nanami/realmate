<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
 <!-- リンク -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<title>ReelMate LOGOUT</title>
</head>
<body>
<div class="outerWrapper">

	<jsp:include page="/WEB-INF/jsp/inc/header.jsp" />
	
	<main class="wrapper">
		<p class="msg_info">ログアウトしますか？</p>
		<form action="Logout" method="post">
			<button type="button" onclick="history.back()" class="nav_btn"><i class="fa-solid fa-arrow-rotate-left"></i>戻る</button>
			<input type="submit" name="logout" value="ログアウト" class="nav_btn">
		</form>
	</main>
	
	<jsp:include page="/WEB-INF/jsp/inc/footer.jsp" />
	
</body>
</html>