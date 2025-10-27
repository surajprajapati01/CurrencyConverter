package com.currencyconverter.servlet;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String email = req.getParameter("email");
    String password = req.getParameter("password");
    User u = UserDAO.login(email, password);
    if (u != null) {
        req.getSession().setAttribute("user", u);
        resp.sendRedirect(req.getContextPath() + "/converter");
    } else {
        req.setAttribute("error", "Invalid credentials");
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }

  }
}

