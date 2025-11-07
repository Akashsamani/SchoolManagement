package com.filter;

import javax.servlet.*;
import javax.servlet.http.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import java.io.IOException;

public class UserInputValidationFilter implements Filter {
    private static final Logger logger = LogManager.getLogger(UserInputValidationFilter.class);
    public void init(FilterConfig config) {}

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {


        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String uri = req.getRequestURI();
        System.out.println(uri);
        logger.info(uri);
        if (uri.endsWith("/addUser")) {
            String name = req.getParameter("name");
            String lastName = req.getParameter("last_name");
            String number = req.getParameter("number");
            String email = req.getParameter("email");
            String password = req.getParameter("password");

            String error = null;

            if (name == null || name.trim().isEmpty()) {
                error = "Name is required.";
            } else if (lastName == null || lastName.trim().isEmpty()) {
                error = "Last Name is required.";
            } else if (number == null || !number.matches("\\d{10,15}")) {
                error = "Number must be 10 to 15 digits.";
            } else if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@.+$")) {
                error = "Invalid email format.";
            } else if (password == null || password.length() < 6) {
                error = "Password must be at least 6 characters.";
            }

            if (error != null) {
                req.setAttribute("errorMessage", error);
                req.getRequestDispatcher("/AddUser.jsp").forward(req, res);
                return;
            }
        }

        chain.doFilter(request, response);
    }

    public void destroy() {}
}
