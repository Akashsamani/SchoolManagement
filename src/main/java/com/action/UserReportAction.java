package com.action;

import java.io.*;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts2.ServletActionContext;
import org.apache.struts2.util.ServletContextAware;  // ✅ correct import
import org.apache.struts2.interceptor.SessionAware;

import com.dao.UserDao;
import com.daoimpl.UserDaoimpl;
import com.model.User;
import com.opensymphony.xwork2.ActionSupport;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

public class UserReportAction extends ActionSupport implements SessionAware, ServletContextAware {

    private Map<String, Object> session;
    private ServletContext servletContext;  // will be injected automatically

    private UserDao userDao = new UserDaoimpl();

    @Override
    public void setServletContext(ServletContext servletContext) {
        this.servletContext = servletContext;
    }

    @Override
    public void setSession(Map<String, Object> session) {
        this.session = session;
    }

    @Override
    public String execute() throws Exception {
        List<User> users = userDao.getAllUsers(); // Get all users from DB

        if (users == null || users.isEmpty()) {
            return ERROR;
        }

        // Get absolute path of the JRXML file
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("reports/UserReport.jrxml");
        if (inputStream==null){
            throw new RuntimeException("jrxml not found");
        }

        // Compile report
        JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);

        // Fill report with User list
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(users);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, dataSource);

        // Export to PDF in memory
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        JasperExportManager.exportReportToPdfStream(jasperPrint,baos);

        // send response back to client
        HttpServletResponse response = ServletActionContext.getResponse();
        response.reset();
        response.setContentType("application/pdf");
        response.setHeader("Content Disposition","attachment; filename=UserList.pdf");
        response.setContentLength(baos.size());

        try(OutputStream outputStream = response.getOutputStream()){
            baos.writeTo(outputStream);
            outputStream.flush();

        }



        return SUCCESS;
    }
}
