package com.kasmoprav.workleaf.service;

import com.kasmoprav.workleaf.entity.Employee;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public interface EmployeeService {

    Employee getEmployeeByEmail(String email);
    Employee getEmployeeById(Long id);
    Employee getEmployeeByUsername(String username);
    Employee updateEmployee(Employee employee);
    List<Employee> getAllManagers();

    Employee assignManager(Long employeeId, Long managerId);
    Employee createEmployee(Employee employee, Long managerId);
    boolean deleteEmployee(Long employeeId);

    UserDetails loadUserByUsername(String username);
    List<Employee> getEmployeesByManager(Long managerId);
    // EmployeeService.java
    boolean changePassword(String username, String oldPassword, String newPassword);

}




