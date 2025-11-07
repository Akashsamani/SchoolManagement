package com.action;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.opensymphony.xwork2.ActionSupport;
import com.util.DbManger;

import com.model.Role;

public class RoleAction extends ActionSupport {
	
	SessionFactory factory=DbManger.getConnection();
	
	private String roleName;
	private int id;
	private Role role;
	public Role getRole() {
		return role;
	}



	public void setRole(Role role) {
		this.role = role;
	}



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}

	private List<Role>	list;

	
	public List<Role> getList() {
		return list;
	}



	public void setList(List<Role> list) {
		this.list = list;
	}



	public String addRole() {
		
	
		try {
			
			Session session=factory.openSession();
			Transaction transaction=session.beginTransaction();
			Role  role=new Role();
			role.setRole(roleName);
			session.save(role);

			transaction.commit();
			System.out.println("Added Successfully...");
			session.close();
  		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		return "SUCCESS";
	}
	
	
	
	public String listRole() {
		
	try {
			
			Session session=factory.openSession();
			Transaction transaction=session.beginTransaction();
		
		
		list=session.createQuery("FROM Role").list();
			transaction.commit();
			System.out.println("Added Successfully...");
			session.close();
  		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		return "SUCCESS";
	}
	
	
	
	
	public String 	deleteRole() {
		

		try {
			
			Session session=factory.openSession();
			Transaction transaction=session.beginTransaction();
		
			
			Role role=(Role) session.get(Role.class,id);
			
			session.remove(role);

			transaction.commit();
			System.out.println("Added Successfully...");
			session.close();
  		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		return "SUCCESS";
	}
	
	
	

		
		public String updateRole() {

			
		    try (Session session = factory.openSession()) {
		    role = (Role) session.get(Role.class, id);
		    System.out.println(role.getId());
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return "SUCCESS";
		}

		public String editRole() {
		    try (Session session = factory.openSession()) {
		        Transaction tx = session.beginTransaction();

		 role=session.get(Role.class, id);
		       role.setRole(roleName); 

		        session.update(role);
		        tx.commit();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return "SUCCESS"; 
		}
	

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}


}
