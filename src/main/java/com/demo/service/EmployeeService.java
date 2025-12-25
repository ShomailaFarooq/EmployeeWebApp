package com.demo.service;

import java.util.List;

import com.demo.beans.Employee;

public interface EmployeeService {

	List<Employee> getAllEmployees();

	void addEmployee(Employee e);

	Employee getById(int id);

	void updateProduct(Employee e);

}
