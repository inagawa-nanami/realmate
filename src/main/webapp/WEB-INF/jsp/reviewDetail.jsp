<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
 <!-- リンク -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<title>ReelMate review詳細</title>
</head>
<body>
<div class="outerWrapper">

	<jsp:include page="/WEB-INF/jsp/inc/header.jsp" />

	<main class="wrapper">
	  <div class="review-detail-card">
	    <h2 class="review-title">${review.title}</h2>
	    <div class="review-info">
	      <span class="review-user">
	        投稿者:
	        <c:choose>
	          <c:when test="${review.user_id == 1}">だいじろう</c:when>
	          <c:otherwise>ななみ</c:otherwise>
	        </c:choose>
	      </span>
	      <span class="review-genre">ジャンル: ${review.genre}</span>
	      <span class="review-year">公開年: ${review.year}</span>
	      <span class="review-date">投稿日: ${review.created_at}</span>
	    </div>
	    <p class="review-comment">${review.comment}</p>
	    <a class="back-btn" href="Review?action=list">一覧に戻る</a>
	  </div>
	</main>
    
	<jsp:include page="/WEB-INF/jsp/inc/footer.jsp" />
		
</div>
</body>
</html>