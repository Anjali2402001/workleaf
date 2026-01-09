package com.kasmoprav.workleaf.controller;

import com.kasmoprav.workleaf.entity.Employee;
import com.kasmoprav.workleaf.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin
public class EmployeeManagementController {

    private final EmployeeRepository employeeRepo;

    public EmployeeManagementController(EmployeeRepository employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    // ---------------- View own profile ----------------
    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployee(@PathVariable Long id,
                                         @AuthenticationPrincipal Employee loggedInUser) {
        // Ensure employee can access only their own profile
        if (!loggedInUser.getId().equals(id)) {
            return ResponseEntity.status(403).body("Access denied");
        }

        return employeeRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ---------------- Update own profile ----------------
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id,
                                            @RequestBody Employee updatedEmployee,
                                            @AuthenticationPrincipal Employee loggedInUser) {
        // Ensure employee can update only their own profile
        if (!loggedInUser.getId().equals(id)) {
            return ResponseEntity.status(403).body("Access denied");
        }

        return employeeRepo.findById(id).map(employee -> {
            employee.setName(updatedEmployee.getName());
            employee.setEmail(updatedEmployee.getEmail());
            // Add other fields employees are allowed to update
            employeeRepo.save(employee);
            return ResponseEntity.ok(employee);
        }).orElse(ResponseEntity.notFound().build());
    }
}
