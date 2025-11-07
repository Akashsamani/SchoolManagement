package com.daoimpl;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Query;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


import com.dao.UserDao;
import com.util.DbManger;

import com.model.User;

public class UserDaoimpl implements UserDao {

	SessionFactory factory=DbManger.getConnection();

	@Override
	public Integer addUser(User user) {
		Integer data=null;
		try {

			Session session=factory.openSession();
			Transaction transaction=session.beginTransaction();

			session.save(user);
			data = 1;
			transaction.commit();
			System.out.println("Added Successfully...");
			session.close();
  		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}

	@Override
	public Integer updateUser(User user) {
	    Integer row=null;

	    	try {
	    		Session session=factory.openSession();
	    		Transaction transaction=session.beginTransaction();


	    		session.saveOrUpdate(user);
	    		row = 1;
	    		transaction.commit();
	    		System.out.println("Added Successfully...");
	    		session.close();
	    	}catch (Exception e) {
	    		e.printStackTrace();
		}
		return row;
	}

	@Override
	public Integer deleteUser(int id) {
		Integer row=0;
		try {
		Session session=factory.openSession();
			Transaction transaction=session.beginTransaction();

		User user=session.get(User.class, id);
			System.out.println(user.getName());
		session.delete(user);
			transaction.commit();
		row = 1;

		System.out.println("delete Successfully...");
		session.close();
		} catch (Exception e) {
		e.printStackTrace();
	}
	return row;
	}

	@Override
	public User getById(int id) {
		User user=null;
		try {
			Session session=factory.openSession();
			Transaction transaction=session.beginTransaction();

			user=session.get(User.class, id);
			transaction.commit();
		System.out.println("GEt Successfully...");
			session.close();
		} catch (Exception e) {
		e.printStackTrace();
		}
		return user;
	}

	@Override
	public List<User> users() {

			List<User> list=new ArrayList<User>();
			try {
				SessionFactory factory=DbManger.getConnection();

			Session session=factory.openSession();
			Transaction transaction=session.beginTransaction();

		    list=session.createQuery("FROM User").list();
		    transaction.commit();
		    System.out.println("Successfully saved.");
			session.close();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			return list;
		}

	@Override
	public User getUserByEmailAndPass(String email, String password) {
	    User user = null;
	    Transaction transaction = null;
	    try (Session session = factory.openSession()) {
	        String hql = "FROM User WHERE email = :email AND password = :password";
	        transaction = session.beginTransaction();
	        org.hibernate.query.Query<User> query = session.createQuery(hql, User.class);
	        query.setParameter("email", email);
	        query.setParameter("password", password);


	        user = query.uniqueResult();
            System.out.println(user.getName());
	        transaction.commit();
	        System.out.println("Successfully fetched user.");
	        session.close();
	    } catch (Exception e) {

	        e.printStackTrace();

	    }
	    return user;
	}


	@Override
	public User getUserByEmail(String email) {
	    Session session = factory.openSession();
	    User user=null;
	    try {
	        org.hibernate.Query<User> query = session.createQuery("FROM User WHERE email = :email");
	        query.setParameter("email", email);
	        user= query.uniqueResult();

	        return user;

	    } finally {
	        session.close();
	    }
	}

	@Override
	public List<User> getAllUsers() {
		List<User> list = new ArrayList<>();
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			list = session.createQuery("FROM User", User.class).list();
			transaction.commit();
			System.out.println("All users fetched successfully.");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

}






