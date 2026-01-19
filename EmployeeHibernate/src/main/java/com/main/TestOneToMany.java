package com.main;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.model.Department;
import com.model.Employee;
import com.util.HibernateUtil;

public class TestOneToMany {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Department dept = new Department("IT");

        Employee e1 = new Employee("Ravi", "ravi@gmail.com", 48000);
        Employee e2 = new Employee("Neha", "neha@gmail.com", 52000);

        e1.setDepartment(dept);
        e2.setDepartment(dept);

        List<Employee> list = new ArrayList<>();
        list.add(e1);
        list.add(e2);

        dept.setEmployees(list);

        session.save(dept);

        tx.commit();
        session.close();

        System.out.println("One-to-Many saved successfully!");
    }
}
