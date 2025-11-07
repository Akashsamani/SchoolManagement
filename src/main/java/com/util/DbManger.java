package com.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class DbManger {

    private static SessionFactory factory = null;

    public static SessionFactory getConnection() {
        if (factory == null) {
            try {
                System.out.println("inside struts crud db class");
                StandardServiceRegistry ssr = new StandardServiceRegistryBuilder()
                        .configure("hibernate.cfg.xml")
                        .build();

                factory = new MetadataSources(ssr)
                        .getMetadataBuilder()
                        .build()
                        .getSessionFactoryBuilder()
                        .build();

            } catch (Exception ex) {
                System.err.println("DB creation failed: " + ex);
                ex.printStackTrace();
            }
        }
        return factory;
    }
}

