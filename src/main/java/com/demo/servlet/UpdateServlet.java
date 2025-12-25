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
 * Servlet implementation class UpdateServlet
 */
@WebServlet("/updateEmployee")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id=Integer.parseInt(request.getParameter("id"));
		String nm=request.getParameter("name");
		int age=Integer.parseInt(request.getParameter("age"));
		String dept=request.getParameter("dept");
		Employee e=new Employee(id,nm,age,dept);
		EmployeeService eservice=new EmployeeServiceImpl();
		eservice.updateProduct(e);
		RequestDispatcher rd=request.getRequestDispatcher("displayEmployee");
		rd.forward(request, response);
	}

}
