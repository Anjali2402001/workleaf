package com.kasmoprav.workleaf.controller;

import com.kasmoprav.workleaf.dto.EmployeeListDTO;
import com.kasmoprav.workleaf.dto.RecentActivityDTO;
import com.kasmoprav.workleaf.dto.RegisterEmployeeRequest;
import com.kasmoprav.workleaf.entity.Employee;
import com.kasmoprav.workleaf.entity.Role;
import com.kasmoprav.workleaf.repository.EmployeeRepository;
import com.kasmoprav.workleaf.repository.LeaveRepository;
import com.kasmoprav.workleaf.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {

    private final EmployeeRepository employeeRepo;
    private final LeaveRepository leaveRepo;
    private final PasswordEncoder passwordEncoder;
    private final EmployeeService employeeService;

    // ✅ SINGLE CONSTRUCTOR — THIS IS CRITICAL
    public AdminController(EmployeeRepository employeeRepo,
                           LeaveRepository leaveRepo,
                           PasswordEncoder passwordEncoder,
                           EmployeeService employeeService) {
        this.employeeRepo = employeeRepo;
        this.leaveRepo = leaveRepo;
        this.passwordEncoder = passwordEncoder;
        this.employeeService = employeeService;
    }

    // ---------------- Dashboard ----------------
    @GetMapping("/dashboard")
    public Map<String, Object> adminDashboard() {
        Map<String, Object> data = new HashMap<>();

        long totalAdmins = employeeRepo.findAll().stream()
                .filter(e -> e.getRole() == Role.ADMIN)
                .count();
        data.put("totalAdmins", totalAdmins);

        long totalEmployees = employeeRepo.findAll().stream()
                .filter(e -> e.getRole() != Role.ADMIN)
                .count();
        data.put("totalEmployees", totalEmployees);

        data.put("pendingLeaves", leaveRepo.countByStatus("PENDING"));
        data.put("approvedLeaves", leaveRepo.countByStatus("APPROVED"));
        data.put("rejectedLeaves", leaveRepo.countByStatus("REJECTED"));

        return data;
    }

    // ---------------- Register Employee ----------------
    @PostMapping("/register")
    public ResponseEntity<?> registerEmployee(
            @RequestBody RegisterEmployeeRequest request) {

        if (employeeRepo.findByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        if (employeeRepo.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }


        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setUsername(request.getUsername());
        employee.setDepartment(request.getDepartment());
        employee.setRole(request.getRole());
        employee.setPassword(passwordEncoder.encode("password123"));

        // ✅ THIS IS THE FIX
        if (request.getRole() == Role.EMPLOYEE) {

            if (request.getManagerId() == null) {
                return ResponseEntity.badRequest().body("Manager is required");
            }

            Employee manager = employeeRepo.findById(request.getManagerId())
                    .orElseThrow(() -> new RuntimeException("Manager not found"));

            // 🔧 ADD THIS CHECK (THIS IS THE ANSWER)
            if (manager.getRole() != Role.MANAGER) {
                return ResponseEntity
                        .badRequest()
                        .body("Selected user is not a manager");
            }

            employee.setManager(manager);
        }

        employeeRepo.save(employee);

        return ResponseEntity.ok("Employee registered successfully");
    }


    // ---------------- Get Managers ----------------
    @GetMapping("/managers")
    public ResponseEntity<?> getManagers() {
        return ResponseEntity.ok(
                employeeRepo.findByRole(Role.MANAGER)
                        .stream()
                        .map(e -> {
                            Map<String, Object> map = new HashMap<>();
                            map.put("id", e.getId());
                            map.put("name", e.getName());
                            return map;
                        })
                        .toList()
        );
    }

    // ---------------- Assign Manager ----------------
    @PutMapping("/employees/{employeeId}/assign-manager/{managerId}")
    public Employee assignManager(@PathVariable Long employeeId,
                                  @PathVariable Long managerId) {
        return employeeService.assignManager(employeeId, managerId);
    }

    @GetMapping("/employees")
    public List<EmployeeListDTO> getAllEmployees() {
        System.out.println("fetching employees");
        return employeeRepo.findAll()
                .stream()
                .map(e -> new EmployeeListDTO(
                        e.getId(),
                        e.getName(),
                        e.getEmail(),
                        e.getRole().name(),
                        e.getDepartment(),
                        e.getManager() != null ? e.getManager().getName() : "-"
                ))
                .toList();
    }



    @DeleteMapping("/employees/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        try {
            employeeService.deleteEmployee(id);
            return ResponseEntity.ok("Employee deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("Failed to delete employee: " + e.getMessage());
        }
    }
    @GetMapping("/recent-activities")
    public List<RecentActivityDTO> getRecentActivities() {
        return leaveRepo.findTop5ByOrderByCreatedAtDesc()
                .stream()
                .map(l -> new RecentActivityDTO(
                        l.getId(),
                        l.getEmployee().getName(),
                        "Leave",
                        l.getStatus(),
                        l.getCreatedAt().toLocalDate().toString() // format as needed
                ))
                .toList();
    }


}
