package com.action;

import java.util.Map;

import org.apache.struts2.interceptor.SessionAware;
import org.mindrot.jbcrypt.BCrypt;

import com.dao.UserDao;
import com.daoimpl.UserDaoimpl;
import com.opensymphony.xwork2.ActionSupport;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.model.User;

public class UpdateAction extends ActionSupport implements SessionAware {
	
	
	UserDao dao=new UserDaoimpl();
	private int id;
	private String name;
	private String last_name;
	private String number;
	private String email;
	private String password;
	private User user;
	private Map<String, Object> session;
	 private static final Logger logger = LogManager.getLogger(UpdateAction.class);
	
	public Map<String, Object> getSession() {
		return session;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getLast_name() {
		return last_name;
	}



	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}



	public String getNumber() {
		return number;
	}



	public void setNumber(String number) {
		this.number = number;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}





	
	
	
	public User getUser() {
		return user;
	}



	public void setUser(User user) {
		this.user = user;
	}



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String updateUser() {
		
		 User user1 = (User) session.get("user");
		 this.user=dao.getById(id);
		 if(user1 ==null) {
			 return "ERROR";
		 }
		 else {
			 System.out.println(user.getName());
				return "SUCCESS";
		 }
		
		}
	
	
	
	
	
	public String editUser() {
		
		
		User user=dao.getById(id);
		if (user ==null) {
			 logger.info("Editing user dosennt exsist");
			return "ERROR";
		}else {
			
			 user.setName(name);
			 user.setLast_name(last_name);
			 user.setNumber(number);
			 user.setEmail(email);

		      String secreatKey=BCrypt.gensalt();
			 String hashedPassword = BCrypt.hashpw(password,secreatKey);
			 user.setPassword(hashedPassword);

	         user.setSecretKey(secreatKey);
			 
			 dao.updateUser(user);

			 logger.info("Editing user with ID: " + id);
			System.out.println(user.getName());
			return "SUCCESS";
		}
		
	}



	@Override
	public void setSession(Map<String, Object> session) {
		this.session=session;
		
	}

}