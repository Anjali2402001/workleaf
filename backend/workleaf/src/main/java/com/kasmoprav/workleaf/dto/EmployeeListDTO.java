package com.kasmoprav.workleaf.dto;

public class EmployeeListDTO {

    private Long id;
    private String name;
    private String email;
    private String role;
    private String department;
    private String managerName;

    public EmployeeListDTO(Long id,
                           String name,
                           String email,
                           String role,
                           String department,
                           String managerName) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.department = department;
        this.managerName = managerName;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getDepartment() { return department; }
    public String getManagerName() { return managerName; }
}
