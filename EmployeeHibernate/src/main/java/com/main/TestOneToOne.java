package com.main;



import org.hibernate.Session;
import org.hibernate.Transaction;

import com.model.Employee;
import com.model.Passport;
import com.util.HibernateUtil;

public class TestOneToOne {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Passport p = new Passport("A1234567", "India");

        Employee e = new Employee("Amit", "amit@gmail.com", 55000);  // e is in transient state
        e.setPassport(p);   // setting relationship

        session.save(e);   // saves both because of Cascade.ALL  // now it becomes PERSISTENT

        tx.commit();
        session.close(); // now e is DETACHED state
        
       // session.update(e);// REATTACHED
       // session.delete(emp);   // <-- REMOVED state

        System.out.println("One-to-One saved successfully!");
    }
}
