package com.currencyconverter.servlet;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ConvertServlet extends HttpServlet {
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    double amount = Double.parseDouble(req.getParameter("amount"));
    String from = req.getParameter("fromCurrency");
    String to = req.getParameter("toCurrency");

    double fromRate = CurrencyDAO.getRate(from);
      double toRate = CurrencyDAO.getRate(to);

      double converted = (amount / fromRate) * toRate;

      // Save transaction if logged in
      User user = (User) req.getSession().getAttribute("user");
      if (user != null) {
        TransactionDAO.save(user.getId(), from, to, amount, converted);
      }

      req.setAttribute("convertedAmount", converted);
      req.setAttribute("from", from);
      req.setAttribute("to", to);
      req.setAttribute("amount", amount);
      req.setAttribute("currencies", CurrencyDAO.getAll());
      req.getRequestDispatcher("converter.jsp").forward(req, resp);
  }
}

