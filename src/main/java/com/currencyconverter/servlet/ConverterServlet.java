package com.currencyconverter.servlet;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.List;

public class ConverterServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("currencies", CurrencyDAO.getAll());
        req.getRequestDispatcher("converter.jsp").forward(req, resp);
    }
}
