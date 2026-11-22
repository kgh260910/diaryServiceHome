<%@page import="com.home.member.Config"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

	<jsp:include page="./view/include/title.jsp/">

</head>
<body>

	<h2>HOME</h2>
	
	<%
	HttpSession httpSession = request.getSession();
	Object object = httpSession.getAttribute(Config.SIGNINED_MEMBER_ID);
	
	if (object != null) {
	%>
	
		<a href="/firstpjt">home</a>
		&nbsp;&nbsp; | &nbsp;&nbsp;
		<a href="/firstpjt/signout.mem">sign-out</a>
		&nbsp;&nbsp; | &nbsp;&nbsp;
		<a href="/firstpjt/modify.mem">modify</a>
		&nbsp;&nbsp; | &nbsp;&nbsp;
		<a href="/firstpjt/delete.mem">delete</a>
	<%
	} else {
	%>
		<a href="/firstpjt">home</a>
		&nbsp;&nbsp; | &nbsp;&nbsp;
		<a href="/firstpjt/signup.mem">sign-up</a>
		&nbsp;&nbsp; | &nbsp;&nbsp;
		<a href="/firstpjt/signin.mem">sign-in</a>
	<%
	}
	%>

</body>
</html>