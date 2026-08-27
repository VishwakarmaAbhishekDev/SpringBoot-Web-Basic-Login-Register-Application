<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<c:if test = "${not empty failed}" >

<h4 style="color:red"> ${failed}  </h4>

</c:if>

<form action="loginPage" method="post">

Email : <input type="email" name  = "email"><br/><br/>
Password : <input type="password" name = "password"><br/><br/>

<input type="submit" value="LogIn">

</form><br/><br/>

If not register <a href="/regPage"> Register </a>

</body>
</html>