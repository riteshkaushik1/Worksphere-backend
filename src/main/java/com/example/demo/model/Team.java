package com.example.demo.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Many teams can belong to one department
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    // One employee acts as the Team Leader
    @ManyToOne
    @JoinColumn(name = "leader_id")
    private Employee leader;

    // Many-to-Many relationship between Employees and Teams
    @ManyToMany
    @JoinTable(
        name = "team_members",
        joinColumns = @JoinColumn(name = "team_id"),
        inverseJoinColumns = @JoinColumn(name = "employee_id")
    )
    @JsonIgnoreProperties("teams") // Prevents infinite JSON recycling loops
    private List<Employee> members;

    public Team() {}

    public Team(String name, Department department, Employee leader, List<Employee> members) {
        this.name = name;
        this.department = department;
        this.leader = leader;
        this.members = members;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public Employee getLeader() { return leader; }
    public void setLeader(Employee leader) { this.leader = leader; }

    public List<Employee> getMembers() { return members; }
    public void setMembers(List<Employee> members) { this.members = members; }
}