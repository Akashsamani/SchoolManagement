package com.action;

import com.opensymphony.xwork2.ActionSupport;
import com.daoimpl.UserDaoimpl;
import com.daoimpl.UserPermissionDAO;

import com.model.User;
import com.model.Permission;
import com.model.Role;
import com.model.User_Permission;

import java.util.ArrayList;
import java.util.List;

public class AssignUserPermissionAction extends ActionSupport {

    private int userId;
    private List<Integer> permissionIds;
    UserDaoimpl userDao = new UserDaoimpl();
    
    UserPermissionDAO userPermissionDAO = new UserPermissionDAO();

  
    public int getUserId() {
		return userId;
	}

	public List<Integer> getPermissionIds() {
		return permissionIds;
	}

	public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setPermissionIds(List<Integer> permissionIds) {
        this.permissionIds = permissionIds;
    }

    @Override
    public String execute() {
        try {
      
//       
//            userPermissionDAO.deleteByUserId(userId);
//
//     
//            User user = userDao.getById(userId);
//
//         
//            List<User_Permission> assign= new ArrayList<>();
//  
//            if (permissionIds != null) {
//                for (Integer pid : permissionIds) {
//                	System.out.println(pid);
//                    Permission permission = userPermissionDAO.getPermissionById(pid);
//                    User_Permission up = new User_Permission();
//                    up.setUser(user);
//                    up.setPermission(permission);
//                    assign.add(up);
//                }
//            }
//
//            userPermissionDAO.saveAll(assign); 
        	
        	
        	
        userPermissionDAO.deleteByUserId(userId);
        
      User  user= userDao.getById(userId);
      
      List<User_Permission> assign= new ArrayList<User_Permission>();
      
      if(permissionIds !=null ) {
    	  
    	  for(Integer ps: permissionIds) {
    		  
    		  System.out.println("Permission ID :"+ps);
    		  
    		  Permission permission =userPermissionDAO.getPermissionById(ps);
    		  
    		  User_Permission user_Permission=new User_Permission();
    		  
    		  user_Permission.setPermission(permission);
    		  user_Permission.setUser(user);
    		  assign.add(user_Permission);
    		  
    	  }
    	  
    	  userPermissionDAO.saveAll(assign);
    	  
      }
        
        

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "SUCCESS";
    }

    	
    	
    	
    }

