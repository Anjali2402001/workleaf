package com.kasmoprav.workleaf.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "employees")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String username;
    private String password;
    private String department;

    @Column(name = "employee_code", unique = true)
    private String employeeCode;

    // Employee → Manager
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Employee manager;

    // Manager → Team
    @OneToMany(mappedBy = "manager", cascade = CascadeType.ALL)
    @JsonIgnoreProperties({"manager", "hibernateLazyInitializer", "handler"})
    private List<Employee> team;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Leave> leaves;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(name = "available_leaves")
    private int availableLeaves = 15;

    @Column(name = "leaves_taken")
    private int leavesTaken = 0;

    @Column(name = "working_hours")
    private int workingHours;

    @Column(name = "missing_swipes")
    private int missingSwipes = 0;
}
