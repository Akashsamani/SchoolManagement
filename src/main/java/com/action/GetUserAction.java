package com.action;

import org.hibernate.SessionFactory;

import com.dao.UserDao;
import com.daoimpl.UserDaoimpl;

import com.opensymphony.xwork2.ActionSupport;
import com.util.DbManger;

import com.model.User;

public class GetUserAction extends ActionSupport {

    private int id;
    private String source;
    private com.model.User user;
    UserDao dao=new UserDaoimpl();
    public String execute() {
        user = dao.getById(id);

        SessionFactory sessionFactory = DbManger.getConnection();
        boolean isCached = sessionFactory.getCache().containsEntity(User.class, id);
        source = isCached ? "From Second-Level Cache" : "From Database";

        return "SUCCESS";

    }

    
    public void setId(int id) {
    	
    	this.id = id; 
    	}
    public int getId() { return id; }

    public User getUser() { return user; }
}
