package com.action;
import java.util.List;
import java.util.Map;
import org.apache.struts2.interceptor.SessionAware;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.mindrot.jbcrypt.BCrypt;

import com.dao.UserDao;
import com.daoimpl.UserDaoimpl;
import com.opensymphony.xwork2.ActionSupport;
import com.util.DbManger;


import com.model.Role;
import com.model.User;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class AddUser extends ActionSupport implements SessionAware{

	private String name;
	private String last_name;
	private String number;
	private String email;
	private String password;
	private int roleId;
	
	
	SessionFactory factory =DbManger.getConnection();
			
			public int getRoleId() {
		return roleId;
	}

	public void setRoleId(int roleId) {
		this.roleId = roleId;
	}


	private static final Logger logger = LogManager.getLogger(AddUser.class);
	private Map<String, Object> session;
	UserDao userDao =new UserDaoimpl();
	
	@Override
	public void setSession(Map<String, Object> session) {
	
		this.session=session;
		logger.info("set session");
	}	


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

	public String addUser() {
	    User user1 = (User) session.get("user");

	    if (user1 == null) {
	        System.out.println("Admin user not found in session.");
	        return "ERROR";
	    }

	    User user = new User();
	    user.setName(name);
	    user.setLastName(last_name);
	    user.setNumber(number);
	    user.setEmail(email);

	    String secreatKey=BCrypt.gensalt();
	      String hashedPassword = BCrypt.hashpw(password,secreatKey);
		    user.setPassword(hashedPassword);

		    user.setSecretKey(secreatKey);
		    
	    Session hSession = factory.openSession();
	    Role role = hSession.get(Role.class, roleId);
	    user.setRole(role);

	    userDao.addUser(user);
	    logger.info("User added: " + user.getName());

	    return "SUCCESS";
	}

}