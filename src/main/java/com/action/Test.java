package com.action;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;


import com.opensymphony.xwork2.ActionSupport;

import com.util.DbManger;

import com.model.Country;

public class Test extends ActionSupport {

    private List<Country> countries;


    public String comboBox() { 
        SessionFactory factory = DbManger.getConnection();
        Session session = factory.openSession();

        countries = session.createQuery("FROM Country", Country.class).list();  

        for(Country country:countries) {
        	
        	System.out.println(country.getName());
        }
        
        
        session.close();
      

        return "SUCCESS";
    }

    public List<Country> getCountries() {
        return countries;
    }

    public void setCountries(List<Country> countries) {
        this.countries = countries;
    }
    
    
    
   
}
