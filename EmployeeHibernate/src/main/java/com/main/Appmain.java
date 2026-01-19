package com.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.dao.EmployeeDAO;
import com.model.Employee;
import com.util.HibernateUtil;

public class Appmain {
	
	public static void main(String args[]) {
	
		
		

        EmployeeDAO empdao = new EmployeeDAO();

        // 1️ CREATE
        Employee e1 = new Employee("Dhruv", "dhruv@gmail.com", 50000);
        empdao.saveEmployee(e1);

        Employee e2 = new Employee("Rahul", "rahul@gmail.com", 45000);
        empdao.saveEmployee(e2);

        // 2️ READ (Get by ID)
        System.out.println("\nFetching Employee with ID 1:");
        Employee emp = empdao.getEmployeeById(1);
        if (emp != null) {
            System.out.println(emp.getName() + " | " + emp.getEmail() + " | " + emp.getSalary());
        }

        // 3️ READ (Get All)
        System.out.println("\nAll Employees:");
        List<Employee> list = empdao.getAllEmployees();
        for (Employee e : list) {
            System.out.println(e.getId() + " | " + e.getName() + " | " + e.getEmail() + " | " + e.getSalary());
        }

        // 4️ UPDATE
        System.out.println("\nUpdating Employee with ID 1:");
        empdao.updateEmployee(1, "newdhruv@gmail.com", 60000);

        // 5️ DELETE
        System.out.println("\nDeleting Employee with ID 2:");
        empdao.deleteEmployee(2);

	}

	
}
