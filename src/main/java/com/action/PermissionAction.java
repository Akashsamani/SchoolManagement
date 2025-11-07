package com.action;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.opensymphony.xwork2.ActionSupport;
import com.util.DbManger;

import com.model.Permission;

public class PermissionAction extends ActionSupport {

	SessionFactory factory = DbManger.getConnection();
	
	

	private List<Permission> permissions;

	private String permissionName;

	private int id;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public List<Permission> getPermissions() {
		return permissions;
	}

	public void setPermissions(List<Permission> permissions) {
		this.permissions = permissions;
	}

	public String addPermission() {
		try {

			Session session = factory.openSession();
			Transaction transaction = session.beginTransaction();
			Permission permission = new Permission();
			permission.setPermission(permissionName);
			session.save(permission);

			transaction.commit();
			System.out.println("Added Successfully...");
			session.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return "SUCCESS";
	}

	public String listPermission() {
		try {

			Session session = factory.openSession();

			permissions = session.createQuery("FROM Permission").list();

			System.out.println("listget Successfully...");
			for (Permission permission : permissions) {

				System.out.println(permission.getPermission());
			}
			session.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return "SUCCESS";
	}

	
	
	
	public String deletePermission() {
		try {
         
			Session session=factory.openSession();
			Transaction transaction=session.beginTransaction();
			
			 Permission  permission=(Permission)session.get(Permission.class, id);
			
			session.remove(permission);

		

			transaction.commit();
			System.out.println("Added Successfully...");
			session.close();

			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return "SUCCESS";
	}

	public String getPermissionName() {
		return permissionName;
	}

	public void setPermissionName(String permissionName) {                
		this.permissionName = permissionName;
	}
}
