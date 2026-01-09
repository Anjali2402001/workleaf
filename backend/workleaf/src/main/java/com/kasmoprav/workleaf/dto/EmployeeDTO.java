package com.kasmoprav.workleaf.dto;

import java.util.List;

public class EmployeeDTO {
    private Long id;
    private String name;
    private String email;
    private String username;
    private String department;
    private String role;
    private int availableLeaves;
    private int leavesTaken;
    private int workingHours;
    private int missingSwipes;

    private Long managerId;
    private String managerName;

    private List<LeaveDTO> leaves;
    private List<EmployeeDTO> team;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public int getAvailableLeaves() { return availableLeaves; }
    public void setAvailableLeaves(int availableLeaves) { this.availableLeaves = availableLeaves; }
    public int getLeavesTaken() { return leavesTaken; }
    public void setLeavesTaken(int leavesTaken) { this.leavesTaken = leavesTaken; }
    public int getWorkingHours() { return workingHours; }
    public void setWorkingHours(int workingHours) { this.workingHours = workingHours; }
    public int getMissingSwipes() { return missingSwipes; }
    public void setMissingSwipes(int missingSwipes) { this.missingSwipes = missingSwipes; }
    public Long getManagerId() { return managerId; }
    public void setManagerId(Long managerId) { this.managerId = managerId; }
    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { this.managerName = managerName; }
    public List<LeaveDTO> getLeaves() { return leaves; }
    public void setLeaves(List<LeaveDTO> leaves) { this.leaves = leaves; }
    public List<EmployeeDTO> getTeam() { return team; }
    public void setTeam(List<EmployeeDTO> team) { this.team = team; }
}
