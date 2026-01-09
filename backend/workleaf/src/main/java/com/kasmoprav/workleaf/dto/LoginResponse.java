package com.kasmoprav.workleaf.dto;

public class LoginResponse {

    private Long id;
    private String employeeCode;
    private String name;
    private String department;
    private String role;
    private String message;



    public LoginResponse(Long id, String employeeCode, String name, String department, String role, String message) {
        this.id = id;
        this.employeeCode = employeeCode;
        this.name = name;
        this.department = department;
        this.role = role;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public String getEmployeeCode() { return employeeCode;}

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getRole() {
        return role;
    }

    public String getMessage() {
        return message;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmployeeCode(String employeeCode) {this.employeeCode = employeeCode;}

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
