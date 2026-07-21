package com.example.demo.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // One department can have many employees
    @OneToMany(mappedBy = "department")
    @JsonIgnoreProperties("department") // Prevents infinite recursion during JSON mapping
    private List<Employee> employees;

    public Department() {}

    public Department(String name) {
        this.name = name;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    // One department can host many projects
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    @com.fasterxml.jackson.annotation.JsonManagedReference(value = "department-project")
    private List<Project> projects;

    // (Don't forget to add/generate the getter and setter for projects below!)
    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }
}