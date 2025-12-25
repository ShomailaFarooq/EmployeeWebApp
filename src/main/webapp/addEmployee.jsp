<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<script src="./js/myscript.js">
</script>
</head>
<body>
<%@ include file="header.html"%>
<form action="addEmployee" method="get" onsubmit="return validateData()">
Employee id <input type="text" name="id" id="id" ><p id="iderr" ></p>
Employee name <input type="text" name="name" id="nm" ><p id="nmerr"></p>
Employee age <input type="text" name="age" id="age"><p id="aerr"></p>
Employee dept <input type="text" name="dept" id="dept" ><p id="derr"></p>

<button type="submit" name="btn">Add Employee</button>
</form>
<%@ include file="footer.html"%>

</body>
</html>