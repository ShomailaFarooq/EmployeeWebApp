<%@ page language="java" import="java.util.List,com.demo.beans.Employee" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<link rel="stylesheet" href="./css/mycss.css">
</head>
<body>
<%@include file="header.html"%>
<table border="2">
<tr><th>Id</th><th>Name</th><th>Age</th><th>Dept</th><th>Action</th></tr>
  <%
     List<Employee> elist=(List<Employee>)request.getAttribute("elist");
     for(Employee e:elist){%>
    	 
    <tr>
    <td><%=e.getId() %></td>
    <td><%=e.getName() %></td>
    <td><%=e.getAge() %></td>
    <td><%=e.getDept() %></td>
    <td><a href="editEmployee?id=<%=e.getId() %>">Update</a></td>
    </tr>	 
    	
    <%} %> 
  
</table>
<a href="addEmployee.jsp">Add Employee</a>
<%@include file="footer.html"%>
</body>
</html>