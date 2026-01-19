package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.model.Employee;
import com.util.HibernateUtil;

public class EmployeeDaoNew {

    // ---------------- INSERTION ----------------
    public void insertEmployee(Employee emp) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(emp);   // Saves Employee + associated Passport/Department/Projects because of Cascade
        tx.commit();
        session.close();
        System.out.println("Employee inserted successfully!");
    }

    // ---------------- RETRIEVAL (get) ----------------
    public Employee getEmployee(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employee emp = session.get(Employee.class, id);   // Immediate DB hit
        session.close();
        return emp;
    }

    // ---------------- RETRIEVAL (load) ----------------
    public Employee loadEmployee(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employee emp = session.load(Employee.class, id);  // Lazy proxy
        
        // Force initialization while session is open
        emp.getName();  
        emp.getDepartment().getDeptName();

        session.close();
        return emp;
    }

    // ---------------- HQL QUERY ----------------
    public List<Employee> getEmployeesByHQL(double minSalary) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Employee> query = session.createQuery("from Employee where salary >= :minSalary", Employee.class);
        query.setParameter("minSalary", minSalary);
        List<Employee> list = query.list();
        session.close();
        return list;
    }

    // ---------------- NATIVE SQL QUERY ----------------
    public List<Object[]> getEmployeesBySQL(double minSalary) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Object[]> list = session.createNativeQuery(
                "SELECT id, name, email, salary FROM employee_mst  WHERE salary >= :minSalary")
        		.setParameter("minSalary", minSalary).list();
       
        session.close();
        return list;
    }
    
	// --------------insertManager------------------
	public void insertManager(com.model.Manager manager) {
		insertEmployee(manager); // Polymorphism
	}

	// --------------insert Developer------------------

	public void insertDeveloper(com.model.Developer developer) {
		insertEmployee(developer);
	}
	
	//----------------get all employees-----------------
	public List<Employee> getAllEmployees() {
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    List<Employee> list = session.createQuery("from Employee", Employee.class).list();
	    
	    // Force Hibernate to load lazy associations
	    for (Employee e : list) {
	        if (e.getDepartment() != null)
	            e.getDepartment().getDeptName();

	        if (e.getPassport() != null)
	            e.getPassport().getPassportNumber();

	        if (e.getProjects() != null)
	            e.getProjects().size();
	    }
	    session.close();
	    return list;
	}


}

