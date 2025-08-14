package com.sample.Controllers;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginController extends HttpServlet {
	
	protected void doGet(HttpServletRequest request,HttpServletResponse response) 
			throws ServletException, IOException
	{
		RequestDispatcher dispatcher=request.getRequestDispatcher("login.jsp");
		dispatcher.forward(request, response);
	}
	
	protected void doPost(HttpServletRequest request,HttpServletResponse response) 
			throws ServletException, IOException
	{
		String userid=request.getParameter("userid");
		String password=request.getParameter("password");
		
		if(userid.equals("admin") && password.equals("admin"))
		{
			HttpSession session=request.getSession();
			session.setAttribute("userid", userid);
			response.sendRedirect("users");
		}
		else {
			request.setAttribute("errorMessage", "Incorrect UserId/Password");
			RequestDispatcher dispatcher=request.getRequestDispatcher("login.jsp");
			dispatcher.forward(request, response);
		}
	}
}
