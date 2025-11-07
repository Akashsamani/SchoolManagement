package com.daoimpl;


import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.util.DbManger;

import com.model.Permission;
import com.model.Role;
import com.model.User_Permission;

public class UserPermissionDAO {

	SessionFactory factory=DbManger.getConnection();
	
	public List<User_Permission> getPermissionsByUserId(int userId) {
	    try (Session session = factory.getSessionFactory().openSession()) {
	        String hql = "FROM User_Permission WHERE user.id = :userId";
	        Query<User_Permission> query = session.createQuery(hql, User_Permission.class);
	        query.setParameter("userId", userId);
	        return query.list();
	    }
	}

	public Permission getPermissionById(int id) {

	    try (Session session = factory.getSessionFactory().openSession()) {
	        return session.get(Permission.class, id);
	    }
	}

    public List<Permission> getAllPermissions() {
        try (Session session = factory.getSessionFactory().openSession()) {
            String hql = "FROM Permission";
            Query<Permission> query = session.createQuery(hql, Permission.class);
            return query.list();
        }
    }


        public void deleteByUserId(int userId) {
        	
            try (Session session = factory.getSessionFactory().openSession()) {
                Transaction tx = session.beginTransaction();
                Query<?> query = session.createQuery("DELETE FROM User_Permission WHERE user.id = :userId");
                query.setParameter("userId", userId);
                query.executeUpdate();
                tx.commit();
            }
        }

        public void saveAll(List<User_Permission> list) {
            try (Session session = factory.getSessionFactory().openSession()) {
                Transaction tx = session.beginTransaction();
                for (User_Permission up : list) {
                    session.save(up);
                }
                tx.commit();
            }
        }
        
        public List<Role> getRole() {
        	List<Role> roles=new ArrayList<Role>();
        	try {
            Session session = factory.openSession();
             roles=session.createQuery("FROM Role").list();
            session.close();
        	}
        	catch (Exception e) {
    		e.printStackTrace();
    		}
            return roles;
        }
    }



