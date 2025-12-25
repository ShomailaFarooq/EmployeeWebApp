<%@ page language="java"  import="com.demo.beans.Employee" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%@ include file="header.html"%>
<%

  Employee e=(Employee)request.getAttribute("employee");


%>
<form action="updateEmployee" method="get">

Employee id <input type="text" name="id" value="<%=e.getId()%>" readonly>
Employee name <input type="text" name="name" value="<%=e.getName()%>" >
Employee age <input type="text" name="age" value="<%=e.getAge()%>" >
Employee dept <input type="text" name="dept" value="<%=e.getDept()%>" >


<button type="submit" name="btn">Update Employee</button>
</form>
<%@ include file="footer.html"%>
</body>
</html>