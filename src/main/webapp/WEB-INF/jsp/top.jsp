<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
 <!-- リンク -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<title>ReelMate TOP</title>
</head>
<body>
<div class="outerWrapper">

	<jsp:include page="/WEB-INF/jsp/inc/header.jsp" />

	<main class="wrapper">
    <div class="master">
            <a class="nav_btn" href="Review?action=regist">レビューを投稿する</a>
            <a class="nav_btn" href="Review?action=list">レビューを見る</a>
            <a class="nav_btn" href="Logout">ログアウト</a>
    </div>
    </main>
    
		<jsp:include page="/WEB-INF/jsp/inc/footer.jsp" />
  </div><!-- .outerWrapper -->
</body>
</html>