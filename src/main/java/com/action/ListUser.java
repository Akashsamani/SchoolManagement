package com.action;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.SessionAware;

import com.dao.UserDao;
import com.daoimpl.UserDaoimpl;
import com.opensymphony.xwork2.ActionSupport;

import com.model.User;

public class ListUser extends ActionSupport  {

    private static final long serialVersionUID = 1L;

    private UserDao userDao = new UserDaoimpl();
    private List<User> users;

    private static final Logger logger = LogManager.getLogger(ListUser.class);


    public List<User> getUsers() {
        return users;
    }


    public void setUsers(List<User> users) {
        this.users = users;
    }



    public String listUser() {
        HttpServletRequest request = ServletActionContext.getRequest();
        HttpSession session = request.getSession(false);

        User user = (User) session.getAttribute("user");


        if (user == null) {
            System.out.println("ADMIN USER is null (not logged in)");
            return "ERROR";
        } else {
            System.out.println("ADMIN USER: " + user.getName());
            users = userDao.users();
            for(User user2:users) {
            	System.out.println(user2.getName());
            }
            logger.info("Listing all users");
            return "SUCCESS";
        }
    }
}
