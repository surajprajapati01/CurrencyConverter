package com.currencyconverter.servlet;
import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	System.out.println("RegisterServlet reached");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email = req.getParameter("email");

        // Populate User object
        User u = new User();
        u.setUsername(username);
        u.setPassword(password);
        u.setEmail(email);

        boolean ok = false;
		try {
			ok = UserDAO.register(u);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if (ok) {
		    // Redirect to login page with success message (prevents double submission!)
		    resp.sendRedirect(req.getContextPath() + "/login.jsp?msg=registered");
		} else {
		    // Registration failed: Show informative error
		    req.setAttribute("error", "Registration failed. Please try again or use a different email.");
		    req.getRequestDispatcher("register.jsp").forward(req, resp);
		}
    }

    // Recommend using doGet to always forward to register page
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("register.jsp").forward(req, resp);
    }
}


