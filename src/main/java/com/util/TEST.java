package com.util;

import java.util.ArrayList;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

import com.dao.UserDao;
import com.daoimpl.UserDaoimpl;
import com.daoimpl.UserPermissionDAO;

import com.model.Permission;
import com.model.Role;
import com.model.User;
import com.model.User_Permission;

public class TEST {

    public static void main(String[] args) {

        UserDao userDao = new UserDaoimpl();

        User user = new User();
        user.setEmail("test@test.com");
        String password = "test";

        String secreatKey = BCrypt.gensalt();
        String hashedPassword = BCrypt.hashpw(password, secreatKey);
        user.setPassword(hashedPassword);

        user.setName("test");
        user.setSecretKey(secreatKey);

        System.out.println(hashedPassword);
        System.out.println(secreatKey);

        Role role = new Role();
        role.setId(3);
        user.setRole(role);
        // userDao.addUser(user);

        User_Permission user_Permission = new User_Permission();

        Permission permission = new Permission();
        permission.setId(12);

        Permission permission2 = new Permission();
        permission2.setId(5);

        user_Permission.setPermission(permission);
        user_Permission.setPermission(permission2);
        user_Permission.setUser(user);

        UserPermissionDAO dao = new UserPermissionDAO();

        List<User_Permission> list = new ArrayList<User_Permission>();
        list.add(user_Permission);
        // dao.saveAll(list);

        User user2 = userDao.getUserByEmail("test@test.com");

        String storedHashedPassword = user2.getPassword();
        String storedSalt = user2.getSecretKey();

        String enteredHashedPassword = BCrypt.hashpw("test", storedSalt);
        System.out.println("enteredHashedPassword " + enteredHashedPassword);
        System.out.println("$2a$10$sSxq8UKWqUgOVRJ2LDj.Iu");

        if (enteredHashedPassword.equals(storedHashedPassword)) {
            System.out.println("in Login Block");
        } else {
            System.out.println("in else block");
        }
    }
}
