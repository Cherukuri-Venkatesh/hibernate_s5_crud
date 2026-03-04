package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.model.Employee;
import com.model.EmployeeManager;


@WebServlet("/GetData")
public class GetData extends HttpServlet 
{
	private static final long serialVersionUID = 1L;
       
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		
		EmployeeManager em=new EmployeeManager();
		List<Employee> list;
		try 
		{
			response.setContentType("text/html");
			PrintWriter pw=response.getWriter();
			list= em.getData();
			request.setAttribute("slist", list);
			RequestDispatcher rd=request.getRequestDispatcher("read.jsp");
			rd.include(request,response);
			
		}
		catch(Exception e)
		{
			
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		
	}

}
