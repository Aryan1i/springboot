package com.aryan.servlet.service;

import java.util.List;

import com.aryan.servlet.model.Employee;

public interface IEmployeeService {
	public boolean saveEmployee(Employee employee);
	public Employee find(int id);
	public boolean delete(int id);
	public List<Employee> findALL();
	public boolean update(Employee e);
}
