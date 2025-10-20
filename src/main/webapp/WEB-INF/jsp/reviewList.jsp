<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
 <!-- リンク -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<title>ReelMate review list</title>
</head>
<body>
<div class="outerWrapper">

	<jsp:include page="/WEB-INF/jsp/inc/header.jsp" />

	<main class="wrapper">
      <c:forEach var="r" items="${requestScope.reviewList}">
	    <li>
		    <c:choose>
			<c:when test="${r.user_id == 1}">
			だいじろう /
			</c:when>
			<c:otherwise> 
			ななみ /
			</c:otherwise>
			</c:choose>
			<a href="Review?action=detail&id=${r.id}">${r.title}</a>
	    </li>
	    
	  </c:forEach>
    </main>
    
	<jsp:include page="/WEB-INF/jsp/inc/footer.jsp" />
		
</div>
</body>
</html>