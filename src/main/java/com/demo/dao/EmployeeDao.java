package com.demo.dao;

import java.util.List;

import com.demo.beans.Employee;

public interface EmployeeDao {

	List<Employee> findAllEmployees();

	void save(Employee e);

	Employee findById(int id);

	boolean updateEmployee(Employee e);

}
