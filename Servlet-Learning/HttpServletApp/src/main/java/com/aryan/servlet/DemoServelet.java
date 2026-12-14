package com.aryan.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class DemoServelet
 */
@WebServlet(urlPatterns = "/save", loadOnStartup = 1)
public class DemoServelet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	static {
    	System.out.println("*******Servlet Loading*********");
    }
       
    public DemoServelet() {
        super();
        System.out.println("*******Servlet Instantiation*********");
    }

    public void init() throws ServletException {
		System.out.println("*******Servlet Initialization*********");
	}
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Request Processing method...");
		System.out.println("GET RESUEST EXECUTED");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Request Processing method...");
		System.out.println("POST RESUEST EXECUTED");
		
		response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        // Get data from HTML form
        String name = request.getParameter("studentName");
        String contact = request.getParameter("contactNumber");

        // Get multiple checkbox values
        String[] courses = request.getParameterValues("courses");

        // Display data in browser
        out.println("<html>");
        out.println("<body>");

        out.println("<h2>Student Registration Details</h2>");

        out.println("<p>Student Name: " + name + "</p>");
        out.println("<p>Contact Number: " + contact + "</p>");

        out.println("<h3>Selected Courses:</h3>");

        if (courses != null) {
            for (String course : courses) {
                out.println("<p>" + course + "</p>");
            }
        } else {
            out.println("<p>No course selected</p>");
        }

        out.println("</body>");
        out.println("</html>");

        out.close();
	}
	
	public void destroy() {
		System.out.println("*******Servlet DeInstantiation*********");
	}

}
