package com.aryan.servlet.controller;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;


/**
 * Servlet implementation class MyServlet
 */
@WebServlet("/first")
public class MyServlet extends GenericServlet {

	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		out.println("<html><head><title>SERVER RESPONSE</title></head>");
		out.println("<body>");
		out.println("<h1>WORKFLOW FROM GENERICSERVLET</h1>");
		out.println("</body>");
		out.println("</html>");

		out.close();
		
	}

}
