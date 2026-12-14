package com.aryan.servlet.controller;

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
@WebServlet(urlPatterns = "/first", loadOnStartup = 1)
public class MyServlet implements Servlet {

    static {
    	System.out.println("*******Servlet Loading*********");
    }
    public MyServlet() {
    	System.out.println("Servlet Object Hashcode :- " + this.hashCode());
    	System.out.println("*******Servlet Instantiation*********");
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		System.out.println("*******Servlet Initialization*********");
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		System.out.println("*******Servlet DeInstantiation*********");
	}

	/**
	 * @see Servlet#getServletConfig()
	 */
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * @see Servlet#getServletInfo()
	 */
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null; 
	}

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		System.out.println("*******Request Processing through :- " + this.hashCode() + " *********");
		System.out.println("*******ServletRequest Object Hashcode :- " + request.hashCode() + " *********");
		System.out.println("*******ServletRespoce Object Hashcode :- " + response.hashCode() + " *********");
		System.out.println("*******Serve by a thread called :- " + Thread.currentThread().getName() + " *********");
		
		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		out.println("<html><head><title>SERVER RESPONSE</title></head>");
		out.println("<body>");
		out.println("<marquee>WELCOME TO THE WORLD OF WEBAPPLICATION</marquee>");
		out.println("</body>");
		out.println("</html>");

		out.close();
		
		out.close();
	}

}
