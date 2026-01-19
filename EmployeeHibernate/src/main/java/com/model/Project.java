package com.model;


import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int projectId;

    private String projectName;

    @ManyToMany(mappedBy = "projects")
    private List<Employee> employees;

    public Project() {}

    public Project(String projectName) {
        this.projectName = projectName;
    }

    public int getProjectId() { return projectId; }
    public String getProjectName() { return projectName; }
    public List<Employee> getEmployees() { return employees; }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}
