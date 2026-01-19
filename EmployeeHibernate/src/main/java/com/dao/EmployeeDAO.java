package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.model.Employee;
import com.util.HibernateUtil;

public class EmployeeDAO {

    // CREATE (Insert)
    public void saveEmployee(Employee emp) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(emp);

        tx.commit();
        session.close();
        System.out.println("Employee Inserted Successfully!");
    }

    // READ (Get by ID)
    public Employee getEmployeeById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employee emp = session.get(Employee.class, id);
        session.close();
        return emp;
    }

    // READ (Get All Employees)
    public List<Employee> getAllEmployees() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Employee> query = session.createQuery("from Employee", Employee.class);
        List<Employee> list = query.list();

        session.close();
        return list;
    }

    // UPDATE
    public void updateEmployee(int id, String newEmail, double newSalary) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Employee emp = session.get(Employee.class, id);
        if (emp != null) {
            emp.setEmail(newEmail);
            emp.setSalary(newSalary);
            session.update(emp);
            System.out.println("Employee Updated Successfully!");
        } else {
            System.out.println("Employee Not Found!");
        }

        tx.commit();
        session.close();
    }

    // DELETE
    public void deleteEmployee(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Employee emp = session.get(Employee.class, id);
        if (emp != null) {
            session.delete(emp);
            System.out.println("Employee Deleted Successfully!");
        } else {
            System.out.println("Employee Not Found!");
        }

        tx.commit();
        session.close();
    }
}
