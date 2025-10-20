<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
 <!-- リンク -->
 <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<title>ReelMate</title>
</head>
<body>
<div class="outerWrapper">
	<header class="wrapper">
        <div class="logo">
            <img src="${pageContext.request.contextPath}/images/logo.png" alt="">
        </div>
    </header>

<main class="wrapper">
	<div class="error">
		<c:if test="${not empty error}">
	    	<p style="color:red;">${error}</p>
		</c:if>
	</div>
	
	<div class="loginform">
	<form action="Login" method="post">
	    <p class="formstyle"><label for="name">ニックネーム:<input type="text" name="name" id="name"></label></p>
	    <p class="formstyle"><label for="pass" class="pass">パスワード:<input type="password" name="pass" id="pass"></label></p>
	    <input type="submit" name="login" value="ログイン" class="nav_btn vertical">
	</form>
	</div>
</main>
	
</div>
</body>
</html>