package com.main;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.model.Employee;
import com.model.Project;
import com.util.HibernateUtil;

public class TestManyToMany {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Project p1 = new Project("Banking App");
        Project p2 = new Project("E-Commerce Portal");

        Employee e1 = new Employee("Dhruv", "dhruv@gmail.com", 60000);
        Employee e2 = new Employee("Rahul", "rahul@gmail.com", 50000);

        List<Project> projects1 = new ArrayList<>();
        projects1.add(p1);
        projects1.add(p2);
        e1.setProjects(projects1);

        List<Project> projects2 = new ArrayList<>();
        projects2.add(p1);
        e2.setProjects(projects2);

        session.save(p1);
        session.save(p2);
        session.save(e1);
        session.save(e2);

        tx.commit();
        session.close();

        System.out.println("Many-to-Many saved successfully!");
    }
}

