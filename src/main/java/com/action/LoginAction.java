package com.action;

import com.dao.UserDao;
import com.daoimpl.UserDaoimpl;
import com.daoimpl.UserPermissionDAO;

import com.model.User;
import com.opensymphony.xwork2.ActionSupport;


import com.model.User_Permission;

import javax.servlet.http.*;
import javax.servlet.ServletContext;

import org.apache.struts2.ServletActionContext;
import org.mindrot.jbcrypt.BCrypt;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class LoginAction extends ActionSupport {

    private String email;
    private String password;
    private User user;

     UserDao userDao = new UserDaoimpl();
     UserPermissionDAO userPermissionDAO = new UserPermissionDAO();
     private ServletContext context = ServletActionContext.getServletContext();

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

    @SuppressWarnings("unchecked")


    public String login() {
        user = userDao.getUserByEmail(email);

        if (user == null) {
            addActionError("❌ User not found.");
            return "error";
        }

        String storedHashedPassword = user.getPassword();
        String storedSalt =user.getSecretKey();

        String enteredHashedPassword = BCrypt.hashpw(password, storedSalt);
        System.out.println("enteredHashedPassword      :"+enteredHashedPassword);
        System.out.println("storedHashedPassword       :"+storedHashedPassword);


        if(enteredHashedPassword.equals(storedHashedPassword)){


        System.out.println("enteredHashedPassword   in if:"+enteredHashedPassword);
        System.out.println("storedHashedPassword    in if:"+storedHashedPassword);

        HttpServletRequest request = ServletActionContext.getRequest();
        HttpSession session = request.getSession();


        Map<String, HttpSession> loggedInUsers = (Map<String, HttpSession>) context.getAttribute("loggedInUsers");
        if (loggedInUsers == null) {
            loggedInUsers = new ConcurrentHashMap<>();
            context.setAttribute("loggedInUsers", loggedInUsers);
        }

        String userKey = user.getEmail();
        if (loggedInUsers.containsKey(userKey)) {
            HttpSession existingSession = loggedInUsers.get(userKey);
            if (existingSession != null && existingSession != session && existingSession.getAttribute("user") != null) {
                addActionError("⚠ User already logged in.");
                return "alreadyLoggedIn";
            }
        }

        // ✅ Save session
        loggedInUsers.put(userKey, session);
        session.setAttribute("user", user);

        // ✅ Load user permissions
        List<User_Permission> userPermissions = userPermissionDAO.getPermissionsByUserId(user.getId());
        List<String> allowedActions = new ArrayList<>();
        for (User_Permission up : userPermissions) {
            allowedActions.add(up.getPermission().getPermission());
        }
        session.setAttribute("allowedActions", allowedActions);

        // ✅ Role-based return
        String roleName = user.getRole().getRole();
        System.out.println("Logged in as: " + roleName);

        if ("admin".equalsIgnoreCase(roleName)) {
            return "admin";
        } else if ("user".equalsIgnoreCase(roleName)) {
            return "user";
        } else if ("test".equalsIgnoreCase(roleName)) {
            return "test";
        }
        }
        return "success";

    }

    public String logout() {
        HttpServletRequest request = ServletActionContext.getRequest();
        HttpSession session = request.getSession(false);

        if (session != null) {
            User currentUser = (User) session.getAttribute("user");

            if (currentUser != null) {
                Map<String, HttpSession> loggedInUsers = (Map<String, HttpSession>) context.getAttribute("loggedInUsers");
                if (loggedInUsers != null) {
                    loggedInUsers.remove(currentUser.getEmail());
                }
            }

            session.invalidate();
        }

        return "success";
    }

    public String loginPage() {
        return "success";
    }
}
