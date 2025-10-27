package com.currencyconverter.servlet;
import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class TransactionHistoryServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    User user = (User) req.getSession().getAttribute("user");
    if (user == null) {
      resp.sendRedirect("login.jsp");
      return;
    }
    
    System.out.println("User in session ID: " + user.getId());

    List<Transaction> list = TransactionDAO.getByUser(user.getId()); // implement method returning list
    
    System.out.println("Transactions found: " + list.size());

      req.setAttribute("transactions", list);
      req.getRequestDispatcher("history.jsp").forward(req, resp);
  }
}
