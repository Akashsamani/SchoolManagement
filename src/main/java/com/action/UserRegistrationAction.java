package com.action;

import com.model.User;
import com.dao.UserDao;
import com.daoimpl.UserDaoimpl;
import com.opensymphony.xwork2.ActionSupport;
import org.mindrot.jbcrypt.BCrypt;

public class UserRegistrationAction extends ActionSupport {

    private String name;
    private String last_name;
    private String number;

    private String email;
    private String password1;

    UserDao dao = new UserDaoimpl();

    // ========================
    // Direct registration
    // ========================
    public String registerUser() {
        if(name == null || last_name == null|| number == null || email == null || password1 == null) {
            addActionError("All fields are required!");
            return ERROR;
        }

        User user = new User();
        user.setName(name);
        user.setLastName(last_name);
        user.setNumber(number);
        user.setEmail(email);

        // Hash the password
        String secretKey = BCrypt.gensalt();
        String hashedPassword = BCrypt.hashpw(password1, secretKey);
        user.setPassword(hashedPassword);
        user.setSecretKey(secretKey);

        // Save to DB
        dao.addUser(user);

        return "SUCCESS";
    }

    // ========================
    // Getters & Setters
    // ========================
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLast_name(){return last_name;}
    public void setLast_name(String last_name){this.last_name = last_name;}

    public String getNumber(){return number;}
    public void setNumber(String number){this.number = number;}

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword1() { return password1; }
    public void setPassword1(String password1) { this.password1 = password1; }
}
