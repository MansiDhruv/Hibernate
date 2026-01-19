package com.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.model.Employee;

public class HibernateUtil {
	
	
	private static final SessionFactory sf;
	
    static {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Employee.class);
        sf = cfg.buildSessionFactory();
    }

    public static SessionFactory getSessionFactory() {
        return sf;
    }


}
