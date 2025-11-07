package com.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UpdateFilter implements Filter {
    private static final Logger logger = LogManager.getLogger(UpdateFilter.class);
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chin)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String uri=req.getRequestURI();
        System.out.println("IN UPDATE FILTER"+uri);
        logger.info(uri);
        if(uri.endsWith("/editUser")) {

            String name = req.getParameter("name");
            String lastName = req.getParameter("last_name");
            String number = req.getParameter("number");
            String email = req.getParameter("email");
            String password = req.getParameter("password");

            String error = null;

            if (name == null || name.trim().isEmpty()) {
                error = "Name is required.";


            }

        }
        chin.doFilter(request, response);
    }
}
