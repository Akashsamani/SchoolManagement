package com.action;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dao.UserDao;
import com.daoimpl.UserDaoimpl;
import com.opensymphony.xwork2.ActionSupport;

public class DeleteAction extends ActionSupport {
	
	UserDao dao=new UserDaoimpl();
	
	private int id;
    private static final Logger logger = LogManager.getLogger(DeleteAction.class);
	
	
	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String deleteUser() {
		System.out.println("Delete User  :"+id);

		dao.deleteUser(id);
		 logger.info("Deleted user with ID: " + id);
		return "SUCCESS";
	}

}
