<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Succes.jsp</title>
</head>
<body style="background: black; color: white">
<h1>Successfully registered</h1>
<%
	String name =(String) session.getAttribute("name");
	String email =(String) session.getAttribute("email");
	String password =(String) session.getAttribute("password");
	String animal =(String) session.getAttribute("animal");
%>
<h2>hello <%=name %> welcome!</h2> 
<h2>check your mail <%=email %></h2> 
<h2>and pass also <%=password %></h2> 
<h2>say hi to <%=animal%>!</h2> 
</body>
</html>