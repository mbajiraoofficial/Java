package com.sample.Controllers;

import java.io.*;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/logout")
public class LogoutController extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        session.invalidate();

        Cookie fullNameCookie = new Cookie("fullName", "");
        Cookie emailCookie = new Cookie("email", "");
        fullNameCookie.setMaxAge(0);
        emailCookie.setMaxAge(0);
        response.addCookie(fullNameCookie);
        response.addCookie(emailCookie);

        response.sendRedirect("login");
    }

}
