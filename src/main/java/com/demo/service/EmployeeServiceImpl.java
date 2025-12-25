package com.demo.service;

import java.util.List;

import com.demo.beans.Employee;
import com.demo.dao.EmployeeDao;
import com.demo.dao.EmployeeDaoImpl;

public class EmployeeServiceImpl implements EmployeeService {
     EmployeeDao edao;
     
	public EmployeeServiceImpl() {
		this.edao=new EmployeeDaoImpl();
	}
	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> result = edao.findAllEmployees();
        return result ;
	}
	@Override
	public void addEmployee(Employee e) {
		edao.save(e);
		
	}
	@Override
	public Employee getById(int id) {
		return edao.findById(id);
	}
	@Override
	public void updateProduct(Employee e) {
		edao.updateEmployee(e);
		
	}

}
