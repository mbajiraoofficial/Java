package com.sample.Controllers;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginController extends HttpServlet{
	
	@Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
        dispatcher.forward(request, response);
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        

        String username = request.getParameter("username");
        String password = request.getParameter("password");


        if ("admin".equals(username) && "admin".equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("loggedIn", true);


            String fullName = URLEncoder.encode("Admin User", StandardCharsets.UTF_8);
            String email = URLEncoder.encode("admin@example.com", StandardCharsets.UTF_8);

            Cookie fullNameCookie = new Cookie("fullName", fullName);
            Cookie emailCookie = new Cookie("email", email);


            fullNameCookie.setMaxAge(60 * 60); // 1 hour
            emailCookie.setMaxAge(60 * 60); // 1 hour


            response.addCookie(fullNameCookie);
            response.addCookie(emailCookie);


            response.sendRedirect("users");
        } else {

            request.setAttribute("errorMessage", "Invalid credentials. Please try again.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
	}
}
