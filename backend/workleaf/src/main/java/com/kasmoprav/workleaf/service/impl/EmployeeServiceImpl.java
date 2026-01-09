package com.kasmoprav.workleaf.service.impl;

import com.kasmoprav.workleaf.entity.Employee;
import com.kasmoprav.workleaf.entity.Role;
import com.kasmoprav.workleaf.repository.EmployeeRepository;
import com.kasmoprav.workleaf.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService, UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Employee getEmployeeByEmail(String email) {
        return employeeRepository.findByEmail(email).orElse(null);
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    @Override
    public Employee getEmployeeByUsername(String username) {
        return employeeRepository.findByUsername(username).orElse(null);
    }

    @Override
    public Employee updateEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    @Override
    public List<Employee> getAllManagers() {
        return employeeRepository.findByRole(Role.MANAGER);
    }
    @Override
    public List<Employee> getEmployeesByManager(Long managerId) {
        return employeeRepository.findByManagerId(managerId);
    }

    // EmployeeServiceImpl.java
    @Override
    @Transactional
    public boolean changePassword(String username, String oldPassword, String newPassword) {
        Employee emp = employeeRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // validate old password
        if (!passwordEncoder.matches(oldPassword, emp.getPassword())) {
            throw new RuntimeException("Old password is incorrect");
        }

        // validate new password
        if (newPassword.length() < 8) {
            throw new RuntimeException("Password must be at least 8 characters long");
        }

        if (passwordEncoder.matches(newPassword, emp.getPassword())) {
            throw new RuntimeException("New password cannot be same as old password");
        }

        // encode and save
        emp.setPassword(passwordEncoder.encode(newPassword));
        return true;
    }


    @Override
    @Transactional
    public Employee assignManager(Long employeeId, Long managerId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Employee manager = employeeRepository.findById(managerId)
                .orElseThrow(() -> new RuntimeException("Manager not found"));

        if (manager.getRole() != Role.MANAGER) {
            throw new RuntimeException("Selected user is not a manager");
        }

        employee.setManager(manager); // ✅ THIS IS THE KEY
        return employeeRepository.save(employee);
    }

    @Override
    @Transactional
    public Employee createEmployee(Employee employee, Long managerId) {

        // Encode password
        if (employee.getPassword() != null) {
            employee.setPassword(passwordEncoder.encode(employee.getPassword()));
        }
        // 🔴 HARD RULE: EMPLOYEE must have a manager
        if (employee.getRole() == Role.EMPLOYEE) {
            if (managerId == null) {
                throw new RuntimeException("Manager is required for employee");
            }

            Employee manager = employeeRepository.findById(managerId)
                    .orElseThrow(() -> new RuntimeException("Manager not found"));

            if (manager.getRole() != Role.MANAGER) {
                throw new RuntimeException("Selected user is not a manager");
            }

            employee.setManager(manager); // ✅ assign the selected manager

            // ✅ Add this log to check assignment
            logger.info("Assigning manager {} (ID: {}) to employee {}",
                    manager.getName(), manager.getId(), employee.getName());
        }
        employee.setAvailableLeaves(15);   // ✅ FIX
        employee.setLeavesTaken(0);         // ✅ FIX

        // ✅ GENERATE EMPLOYEE CODE HERE
        // ===============================
        long count = employeeRepository.count() + 1;
        employee.setEmployeeCode("EMP" + String.format("%04d", count));
        // Example: EMP0001, EMP0002

        return employeeRepository.save(employee);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Employee employee = employeeRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new org.springframework.security.core.userdetails.User(
                employee.getUsername(),
                employee.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + employee.getRole().name()))
        );

    }

    @Override
    @Transactional
    public boolean deleteEmployee(Long employeeId) {

        // Fetch the employee
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // 🔒 HARD RULE: ADMIN CANNOT BE DELETED
        if (employee.getRole() == Role.ADMIN) {
            throw new IllegalStateException("Admin user cannot be deleted");
        }

        // Remove manager reference from subordinates
        List<Employee> subordinates = employeeRepository.findByManagerId(employeeId);
        subordinates.forEach(sub -> sub.setManager(null));
        employeeRepository.saveAll(subordinates);

        // Delete the employee
        employeeRepository.delete(employee);
        logger.info("Deleted employee: {} (ID: {})", employee.getName(), employee.getId());

        return true;
    }



}
