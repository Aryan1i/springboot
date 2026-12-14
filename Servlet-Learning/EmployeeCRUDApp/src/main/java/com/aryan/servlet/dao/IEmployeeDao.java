package com.aryan.servlet.dao;

import java.util.List;

import com.aryan.servlet.model.Employee;

public interface IEmployeeDao {
	public int saveEmployee(Employee employee);
	public Employee selectById(int id);
	public int delete(int id);
	public List<Employee> readALL();
	public int update(Employee e); 
}
