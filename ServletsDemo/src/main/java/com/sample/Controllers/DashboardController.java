package com.sample.Controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sample.Models.User;

@WebServlet("/users")
public class DashboardController extends HttpServlet {
	
	public static List<User> users = new ArrayList<>();
    public static int userIdCounter = 1;

    static {
        users.add(new User(userIdCounter++, "Harry", "Harry@example.com"));
        users.add(new User(userIdCounter++, "James", "James@example.com"));
        users.add(new User(userIdCounter++, "Clark", "Clark@example.com"));
    }

	@Override
	protected void doGet(HttpServletRequest request,HttpServletResponse response) 
			throws ServletException, IOException
	{
		request.setAttribute("users", users);
		
		RequestDispatcher dispatcher=request.getRequestDispatcher("dashboard.jsp");
		dispatcher.forward(request, response);
	}
}
