package com.main;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Hibernate;

import com.dao.EmployeeDaoNew;
import com.model.Employee;
import com.model.Manager;
import com.model.Passport;
import com.model.Department;
import com.model.Developer;
import com.model.Project;

public class EmployeeRegistrationApp {

    public static void main(String[] args) {

    	EmployeeDaoNew dao = new EmployeeDaoNew();

        // ---------- CREATE OBJECTS ----------
        Passport passport = new Passport("B1234567", "India");
        Department dept = new Department("IT");

        Project p1 = new Project("Banking App");
        Project p2 = new Project("E-Commerce Portal");
        List<Project> projects = new ArrayList<>();
        projects.add(p1);
        projects.add(p2);

        

        Manager m = new Manager();
        m.setName("Mansi");
        m.setEmail("mansi@gmail.com");
        m.setSalary(80000);
        m.setBonus(15000);

        dao.insertManager(m);
        
        Developer d = new Developer();
        d.setName("Rahul");
        d.setEmail("rahul@gmail.com");
        d.setSalary(60000);
        d.setTechnology("Java");

        dao.insertDeveloper(d);

        // ---------- CREATE EMPLOYEE ----------
        Employee emp = new Employee("Dhruv", "dhruv@gmail.com", 60000);
        emp.setPassport(passport);
        emp.setDepartment(dept);
        emp.setProjects(projects);



        // ---------- INSERT EMPLOYEE (Cascade will save all related entities) ----------
        dao.insertEmployee(emp);

        // ---------- RETRIEVE USING GET ----------
        Employee e1 = dao.getEmployee(emp.getId());
        System.out.println("\nGET Employee: " + e1.getName() + " | Dept: " + e1.getDepartment().getDeptName());

        // ---------- RETRIEVE USING LOAD ----------
        Employee e2 = dao.loadEmployee(emp.getId());
        System.out.println("\nLOAD Employee: " + e2.getName() + " | Passport: " + e2.getPassport().getPassportNumber());

        // ---------- HQL QUERY ----------
        System.out.println("\nEmployees with salary >= 50000 (HQL):");
        List<Employee> listHQL = dao.getEmployeesByHQL(50000);
        for (Employee e : listHQL) {
            System.out.println(e.getName() + " | Salary: " + e.getSalary());
        }

        // ---------- SQL QUERY ----------
        System.out.println("\nEmployees with salary >= 50000 (SQL):");
        
        List<Object[]> list = dao.getEmployeesBySQL(50000);

        for (Object[] row : list) {
            System.out.println("--------------------------------");
            System.out.println("ID: " + row[0]);
            System.out.println("Name: " + row[1]);
            System.out.println("Email: " + row[2]);
            System.out.println("Salary: " + row[3]);
        }

        
        List<Employee> listemp = dao.getAllEmployees();

        for (Employee e : listemp) {

            System.out.println("--------------------------------");
            System.out.println("ID: " + e.getId());
            System.out.println("Name: " + e.getName());
            System.out.println("Email: " + e.getEmail());
            System.out.println("Salary: " + e.getSalary());

            // Check subclass type
            if (e instanceof Manager) {
                Manager m1 = (Manager) e;
                System.out.println("Type: Manager");
                System.out.println("Bonus: " + m1.getBonus());
            }
            else if (e instanceof Developer) {
                Developer d1 = (Developer) e;
                System.out.println("Type: Developer");
                System.out.println("Technology: " + d1.getTechnology());
            }
            else {
                System.out.println("Type: Normal Employee");
            }
        }
    }
}
