package com.aryan.servlet.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.aryan.servlet.model.Employee;
import com.aryan.servlet.service.EmployeeServiceImpl;
import com.aryan.servlet.service.IEmployeeService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class EmployeeServlet
 */
@WebServlet(urlPatterns = "/employee/*")

public class EmployeeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public EmployeeController() {
        super();
    }
    
    IEmployeeService service;
    public void init() {
    	service = new EmployeeServiceImpl();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
//		System.out.println(request.getMethod());
//		System.out.println(request.getRequestURL());
//		System.out.println(request.getRequestURI());
//		System.out.println(request.getServletPath());
//		System.out.println(request.getPathInfo());
//		System.out.println(request.getQueryString());
//		System.out.println(request.getScheme());
//		System.out.println(request.getServerName());
//		System.out.println(request.getServerPort());
//		System.out.println(request.getProtocol());
		
		String path = request.getPathInfo();
		
		if(path.equals("/find")) {
			findEmployee(request, response);
		} else if (path.equals("/findAll")) {
			findAllEmployee(request, response);
		} else if (path.equals("/view")) {
			populateEmployee(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String path = request.getPathInfo();
		
		if (path.equals("/insert")) {
	        insertEmployee(request, response);
	    } else if (path.equals("/delete")){
	        deleteEmployee(request, response);
	    } else if (path.equals("/update")) {
	        updateEmployee(request, response);
	    }
	}
	
	private void populateEmployee(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		String seid = request.getParameter("eid");
	    int id = Integer.parseInt(seid);

	    Employee emp = service.find(id);

	    response.setContentType("text/html");
	    PrintWriter pw = response.getWriter();

	    if (emp != null) {

	        pw.println("<html>");
	        pw.println("<body>");

	        pw.println("<h2>Update Employee Details</h2>");

	        pw.println("<form action='update' method='post'>");
	        
	        pw.println("Employee ID: ");
	        pw.println("<input type='text' name='eid' value='" + emp.getEid() + "' readonly>");
	        pw.println("<br><br>");

	        pw.println("Employee Name: ");
	        pw.println("<input type='text' name='ename' value='" + emp.getEname() + "' required>");
	        pw.println("<br><br>");

	        pw.println("Employee Salary: ");
	        pw.println("<input type='number' step='any' name='esal' value='" + emp.getEsal() + "' required>");
	        pw.println("<br><br>");

	        pw.println("Employee Address: ");
	        pw.println("<input type='text' name='addr' value='" + emp.getEaddr() + "' required>");
	        pw.println("<br><br>");

	        pw.println("<input type='submit' value='Update Employee'>");

	        pw.println("</form>");

	        pw.println("</body>");
	        pw.println("</html>");

	    } else {

	        pw.println("<html>");
	        pw.println("<body>");

	        pw.println("<h2 style='color:red;'>Employee Not Found!</h2>");

	        pw.println("</body>");
	        pw.println("</html>");
	    }
	}
	
	private void updateEmployee(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		int eid = Integer.parseInt(request.getParameter("eid"));

	    String name = request.getParameter("ename");
	    double salary = Double.parseDouble(request.getParameter("esal"));
	    String addr = request.getParameter("addr");

	    Employee emp = new Employee(name, salary, addr);
	    emp.setEid(eid);

	    boolean status = service.update(emp);

	    if (status) {
	        response.sendRedirect(request.getContextPath() + "/update-success.html");
	    } else {
	        response.sendRedirect(request.getContextPath() + "/update-failure.html");
	    }
	}
	
	
	private void deleteEmployee(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String seid = request.getParameter("eid");
		int eid = Integer.parseInt(seid);
		boolean status = service.delete(eid);
		
		PrintWriter pw = response.getWriter();
		response.setContentType("text/html");
		
		if(status) {
			pw.println("<html>");
	        pw.println("<body>");

	        pw.println("<h2>Employee Deleted Succesfully</h2>");
	        
	        pw.println("</body>");
	        pw.println("</html>");
	        
		} else {
			
			pw.println("<html>");
	        pw.println("<body>");

	        pw.println("<h2>Employee cant be Deleted</h2>");
	        
	        pw.println("</body>");
	        pw.println("</html>");
		}
	}
	
	private void insertEmployee(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String name = request.getParameter("ename");
		String salary	= request.getParameter("esal");
		String addr	= request.getParameter("eaddr");
		
		Employee e = new Employee(name, Double.parseDouble(salary),addr);
		
		boolean status = service.saveEmployee(e);
		
		if(status) {
	        response.sendRedirect("insert-successs.html");
		} else {
			response.sendRedirect("insert-failure.html");
		}
		
		doGet(request, response);
	}
	
	private void findEmployee(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		String seid = request.getParameter("eid");
		int id = Integer.parseInt(seid);
		Employee emp = service.find(id);
		
		PrintWriter pw = response.getWriter();

	    response.setContentType("text/html");
    	if (emp != null) {

	        pw.println("<html>");
	        pw.println("<body>");

	        pw.println("<h2>Employee Details</h2>");

	        pw.println("<table border='1' cellpadding='10'>");

	        pw.println("<tr>");
	        pw.println("<th>Employee ID</th>");
	        pw.println("<th>Name</th>");
	        pw.println("<th>Salary</th>");
	        pw.println("<th>Address</th>");
	        pw.println("</tr>");

	        pw.println("<tr>");
	        pw.println("<td>" + emp.getEid() + "</td>");
	        pw.println("<td>" + emp.getEname() + "</td>");
	        pw.println("<td>" + emp.getEsal() + "</td>");
	        pw.println("<td>" + emp.getEaddr() + "</td>");
	        pw.println("</tr>");

	        pw.println("</table>");

	        pw.println("</body>");
	        pw.println("</html>");
	    } else {
	        pw.println("<html>");
	        pw.println("<body>");

	        pw.println("<h2 style='color:red;'>Employee Not Found!</h2>");

	        pw.println("</body>");
	        pw.println("</html>");

	    }
	}
	
	private void findAllEmployee(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    List<Employee> employees = service.findALL(); 

	    PrintWriter pw = response.getWriter();
	    response.setContentType("text/html");

	    pw.println("<html>");
	    pw.println("<body>");

	    pw.println("<h2>All Employee Details</h2>");

	    if (employees != null && !employees.isEmpty()) {

	        pw.println("<table border='1' cellpadding='10'>");

	        pw.println("<tr>");
	        pw.println("<th>Employee ID</th>");
	        pw.println("<th>Name</th>");
	        pw.println("<th>Salary</th>");
	        pw.println("<th>Address</th>");
	        pw.println("</tr>");

	        for (Employee emp : employees) {

	            pw.println("<tr>");
	            pw.println("<td>" + emp.getEid() + "</td>");
	            pw.println("<td>" + emp.getEname() + "</td>");
	            pw.println("<td>" + emp.getEsal() + "</td>");
	            pw.println("<td>" + emp.getEaddr() + "</td>");
	            pw.println("</tr>");
	        }

	        pw.println("</table>");

	    } else {
	        pw.println("<h3>No Employees Found!</h3>");
	    }

	    pw.println("</body>");
	    pw.println("</html>");
	}
}
