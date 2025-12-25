package com.demo.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.beans.Employee;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceImpl;


/**
 * Servlet implementation class EditServlet
 */
@WebServlet("/editEmployee")
public class EditServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id=Integer.parseInt(request.getParameter("id"));
		EmployeeService eservice=new EmployeeServiceImpl();
		Employee e=eservice.getById(id);
		request.setAttribute("employee", e);
		RequestDispatcher rd=request.getRequestDispatcher("updateEmployee.jsp");
		rd.forward(request,response);
	}

}
