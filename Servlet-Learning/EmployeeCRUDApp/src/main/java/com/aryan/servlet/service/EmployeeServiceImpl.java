package com.aryan.servlet.service;

import java.util.List;

import com.aryan.servlet.dao.EmployeeDaoImpl;
import com.aryan.servlet.dao.IEmployeeDao;
import com.aryan.servlet.model.Employee;


public class EmployeeServiceImpl implements IEmployeeService {
	IEmployeeDao dao;
	public EmployeeServiceImpl() {
		super();
		dao = new EmployeeDaoImpl();
	}

	public boolean saveEmployee(Employee employee) { 
		int result = dao.saveEmployee(employee); 
		return result > 0;
	}
	
	public Employee find(int id) {
		return dao.selectById(id); 
	}
	
	public boolean delete(int id) {
		int result = dao.delete(id);
		return result > 0;
	}
	
	public List<Employee> findALL() {
		IEmployeeDao dao = new EmployeeDaoImpl();
		
		return dao.readALL();
	}
	
	public boolean update(Employee e) {
		IEmployeeDao dao = new EmployeeDaoImpl();
		return dao.update(e) == 1;
	}
}
 