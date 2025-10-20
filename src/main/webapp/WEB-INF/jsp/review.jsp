<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
 <!-- リンク -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<title>ReelMate review</title>
</head>
<body>
<div class="outerWrapper">

	<jsp:include page="/WEB-INF/jsp/inc/header.jsp" />

	<main class="wrapper">
		<h2>新規レビュー</h2>
		
		<div class="error">
			<c:if test="${not empty error}">
		    	<p style="color:red;">${error}</p><br>
			</c:if>
		</div>
		
		<form action="Review" method="post" class="" >	
		    <input type="hidden" name="step" value="投稿する" >
		
			<label for="title">タイトル：</label>
			<input type="text" name="title" value=""><br>
		
	       	<label for="genre">ジャンル：</label>
			<select name="genre" id="genre">
			    <option value="">選択してください</option>
			    <option value="action">アクション</option>
			    <option value="comedy">コメディ</option>
			    <option value="drama">ドラマ</option>
			    <option value="sf_fantasy">SF／ファンタジー</option>
			    <option value="horror_suspense">ホラー／サスペンス</option>
			    <option value="romance">恋愛</option>
			    <option value="animation">アニメーション</option>
			</select><br>
			
			<label for="year">公開年：</label>
			<select name="year" id="year">
			    <option value="">選択してください</option>
			    <option value="2020s">2020年代</option>
			    <option value="2010s">2010年代</option>
			    <option value="2000s">2000年代</option>
			    <option value="1990s">1990年代</option>
			    <option value="1980s以前">1980年代以前</option>
			</select><br>
		    
	      	<label for="comment">感想：</label>
			<textarea name="comment" rows="5" cols="33"></textarea><br>
			
			<input type="submit" value="投稿する" class="nav_btn">
	    </form>
		
	</main>

	<jsp:include page="/WEB-INF/jsp/inc/footer.jsp" />
	
  </div>
</body>
</html>