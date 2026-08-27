<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<c:if test = "${not empty sucess}" >

<h4 style="color:green"> ${sucess}  </h4>

</c:if>

<c:if test = "${not empty faild}" >

<h4 style="color:red"> ${faild}  </h4>

</c:if>

<form action="registerPage" method="post">

Name : <input type="text" name = "name"><br/><br/>
Email : <input type="email" name  = "email"><br/><br/>
Password : <input type="password" name = "password"><br/><br/>
PhoneNo : <input type="text" name = "phoneNo"><br/><br/>

<input type="submit" value="Register">

</form><br/><br/>

If already register <a href="/logPage"> Login </a>

</body>
</html>