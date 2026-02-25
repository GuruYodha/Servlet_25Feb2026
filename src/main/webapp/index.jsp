<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>welcome to servlet. Served by jsp</h1>
<a href= "<%= request.getContextPath() %>/home"> click on the link to go the home servlet</a>

<form action="<%= request.getContextPath() %>/login" method="post">
username: <input type="text" placeholder="Enter name" name="userName"/> <br>

password: <input type="password" placeholder="Enter password" name="password"/> <br>

<input type="submit" value="login"/>
</form>
</body>
</html>