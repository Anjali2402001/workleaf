package com.kasmoprav.workleaf.controller;

import com.kasmoprav.workleaf.dto.EmployeeDashboardDTO;
import com.kasmoprav.workleaf.dto.LeaveDTO;
import com.kasmoprav.workleaf.dto.MeetingResponseDTO;
import com.kasmoprav.workleaf.entity.Employee;
import com.kasmoprav.workleaf.entity.Leave;
import com.kasmoprav.workleaf.entity.Meeting;
import com.kasmoprav.workleaf.entity.Role;
import com.kasmoprav.workleaf.service.EmployeeService;
import com.kasmoprav.workleaf.service.LeaveService;
import com.kasmoprav.workleaf.service.MeetingService;
import com.kasmoprav.workleaf.service.SwipeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employee")
@CrossOrigin(origins = "http://localhost:3000") // ✅ important for React
public class EmployeeController {

    private final EmployeeService employeeService;
    private final LeaveService leaveService;
    private final SwipeService swipeService;
    private final MeetingService meetingService;

    public EmployeeController(EmployeeService employeeService,
                              LeaveService leaveService,
                              SwipeService swipeService,
                              MeetingService meetingService) {
        this.employeeService = employeeService;
        this.leaveService = leaveService;
        this.swipeService = swipeService;
        this.meetingService = meetingService;
    }

    // ===================== PASSWORD =====================
    @PostMapping("/change-password")
    public ResponseEntity<Map<String, String>> changePassword(
            @RequestBody Map<String, String> payload,
            Principal principal
    ) {
        Map<String, String> response = new HashMap<>();
        try {
            String oldPassword = payload.get("oldPassword");
            String newPassword = payload.get("newPassword");
            String username = principal.getName(); // currently logged-in user

            employeeService.changePassword(username, newPassword, oldPassword);

            response.put("message", "Password changed successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            response.put("message", e.getMessage());
            return ResponseEntity.status(400).body(response);
        } catch (Exception e) {
            response.put("message", "Unexpected server error");
            return ResponseEntity.status(500).body(response);
        }
    }


    // ===================== EMPLOYEE DETAILS =====================
    @GetMapping("/{id}/details")
    public Map<String, Object> getEmployeeDetails(@PathVariable Long id) {

        Employee emp = employeeService.getEmployeeById(id);

        Map<String, Object> response = new HashMap<>();
        response.put("employee", emp);

        List<Leave> grantedLeaves = leaveService.getLeavesByEmployee(id)
                .stream()
                .filter(l -> "APPROVED".equalsIgnoreCase(l.getStatus()))
                .toList();

        response.put("grantedLeaves", grantedLeaves);
        response.put("missingSwipeCards", swipeService.getMissingSwipes(id));
        response.put("totalWorkingHours", swipeService.getTotalHours(id));

        return response;
    }

    // ===================== DASHBOARD =====================
    @GetMapping("/dashboard/{employeeId}")
    public EmployeeDashboardDTO getEmployeeDashboard(@PathVariable Long employeeId) {
        return leaveService.getEmployeeDashboard(employeeId);
    }

    // ===================== LEAVE =====================
    @PostMapping("/apply-leave/{employeeId}")
    public ResponseEntity<Leave> applyLeave(
            @PathVariable Long employeeId,
            @RequestBody Leave leave
    ) {
        Leave savedLeave = leaveService.applyLeave(employeeId, leave);
        return ResponseEntity.ok(savedLeave);
    }

    // ===================== REGISTER =====================
    @PostMapping("/register")
    public Employee registerEmployee(@RequestBody Map<String, Object> payload) {

        Employee employee = new Employee();
        employee.setName((String) payload.get("name"));
        employee.setEmail((String) payload.get("email"));
        employee.setUsername((String) payload.get("username"));
        employee.setPassword((String) payload.get("password"));
        employee.setDepartment((String) payload.get("department"));
        employee.setRole(Role.valueOf((String) payload.get("role")));

        Long managerId = payload.get("managerId") != null
                ? Long.valueOf(payload.get("managerId").toString())
                : null;

        return employeeService.createEmployee(employee, managerId);
    }

    // =====================================================
    // ✅ NEW API: EMPLOYEES UNDER A MANAGER
    // =====================================================
    @GetMapping("/manager/{managerId}/employees")
    public ResponseEntity<List<Employee>> getEmployeesByManager(
            @PathVariable Long managerId
    ) {

        List<Employee> employees = employeeService
                .getEmployeesByManager(managerId)
                .stream()
                .filter(emp -> emp.getRole() == Role.EMPLOYEE) // only employees
                .toList();

        return ResponseEntity.ok(employees);
    }
    /**@GetMapping("/{employeeId}/meetings")
    public List<Meeting> getEmployeeMeetings(@PathVariable Long employeeId) {
        return meetingService.getMeetingsForEmployee(employeeId);
    } */
    // =====================================================
// ✅ EMPLOYEE DASHBOARD → MEETINGS
// =====================================================
    @GetMapping("/{employeeId}/meetings")
    public List<MeetingResponseDTO> getEmployeeMeetings(@PathVariable Long employeeId) {
        return meetingService.getMeetingsByEmployee(employeeId);
    }

}
