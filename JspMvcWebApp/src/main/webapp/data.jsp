<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1><marquee>Welcome, See Your Data</marquee></h1>
	
	<%
		int roll = (int) session.getAttribute("roll");
		String name = (String) session.getAttribute("name");
		int marks =  (int) session.getAttribute("marks");
	
	%>
	
	<h3>Student Roll: <%= roll %></h3>
	<h3>Student Name: <%= name %></h3>
	<h3>Student Marks: <%= marks %></h3>

</body>
</html>