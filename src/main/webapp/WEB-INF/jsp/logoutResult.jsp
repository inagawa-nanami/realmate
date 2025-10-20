<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
 <!-- リンク -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<title>ReelMate LogoutResult</title>
</head>
<body>
<div class="outerWrapper">

	<jsp:include page="/WEB-INF/jsp/inc/header.jsp" />
	
	<main class="wrapper">
		<p class="msg_info">ログアウトしました</p>
		<a class="nav_btn" href="Login">ログイントップへ</a>
	</main>
	
	<jsp:include page="/WEB-INF/jsp/inc/footer.jsp" />
	
</body>
</html>