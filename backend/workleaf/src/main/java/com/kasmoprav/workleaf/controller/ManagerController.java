package com.kasmoprav.workleaf.controller;

import com.kasmoprav.workleaf.dto.EmployeeListDTO;
import com.kasmoprav.workleaf.dto.LeaveApprovalDTO;
import com.kasmoprav.workleaf.dto.LeaveDTO;
import com.kasmoprav.workleaf.dto.MeetingResponseDTO;
import com.kasmoprav.workleaf.entity.Leave;
import com.kasmoprav.workleaf.entity.Meeting;
import com.kasmoprav.workleaf.repository.EmployeeRepository;
import com.kasmoprav.workleaf.repository.MeetingRepository;
import com.kasmoprav.workleaf.service.LeaveService;
import com.kasmoprav.workleaf.service.MeetingService;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/manager")
public class ManagerController {

    private final LeaveService leaveService;
    private final EmployeeRepository employeeRepository;
    private final MeetingRepository meetingRepository;
    private final MeetingService meetingService;

    // ✅ SINGLE constructor – ALL final fields initialized
    public ManagerController(
            LeaveService leaveService,
            EmployeeRepository employeeRepository,
            MeetingRepository meetingRepository,
            MeetingService meetingService
    ) {
        this.leaveService = leaveService;
        this.employeeRepository = employeeRepository;
        this.meetingRepository = meetingRepository;
        this.meetingService = meetingService;

    }

    // ✅ Pending leaves (DTOs)
    @GetMapping("/{managerId}/pending-leaves")
    public List<LeaveApprovalDTO> getPendingLeaves(@PathVariable Long managerId) {
        return leaveService.getPendingLeavesForManager(managerId);
    }

    // ✅ Approve leave
    @PutMapping("/approve-leave/{leaveId}")
    public Leave approveLeave(@PathVariable Long leaveId) {
        return leaveService.approveLeave(leaveId);
    }

    // ✅ Reject leave
    @PutMapping("/reject-leave/{leaveId}")
    public Leave rejectLeave(@PathVariable Long leaveId) {
        return leaveService.rejectLeave(leaveId);
    }

    // ✅ Employees under this manager
    @GetMapping("/{managerId}/employees")
    public List<EmployeeListDTO> getEmployeesUnderManager(@PathVariable Long managerId) {
        return employeeRepository.findByManagerId(managerId)
                .stream()
                .map(emp -> new EmployeeListDTO(
                        emp.getId(),
                        emp.getName(),
                        emp.getEmail(),
                        emp.getRole().name(),
                        emp.getDepartment(),
                        emp.getManager() != null ? emp.getManager().getName() : "-"
                ))
                .toList();
    }
    @GetMapping("/{managerId}/details")
    public Map<String, Object> getManagerDetails(@PathVariable Long managerId) {
        var manager = employeeRepository.findById(managerId).orElseThrow();

        Map<String, Object> response = new HashMap<>();
        response.put("id", manager.getId());
        response.put("name", manager.getName());
        response.put("department", manager.getDepartment());

        return response;
    }

    // ✅ Dashboard stats
    @GetMapping("/{managerId}/dashboard-stats")
    public Map<String, Long> getDashboardStats(@PathVariable Long managerId) {

        // Total team members
        long totalTeamMembers = employeeRepository.countByManagerId(managerId);

        // Use Leave entities to calculate weekly approved leaves
        List<Leave> approvedLeaves = leaveService.getAllLeaves(); // get all leaves
        approvedLeaves = approvedLeaves.stream()
                .filter(l -> l.getManager() != null
                        && l.getManager().getId().equals(managerId)
                        && "APPROVED".equalsIgnoreCase(l.getStatus()))
                .toList();

        // Count approved leaves in current week
        LocalDate now = LocalDate.now();
        LocalDate startOfWeek = now.with(DayOfWeek.MONDAY);
        LocalDate endOfWeek = startOfWeek.plusDays(6);

        long approvedThisWeek = approvedLeaves.stream()
                .filter(l -> l.getAppliedOn() != null
                        && !l.getAppliedOn().isBefore(startOfWeek)
                        && !l.getAppliedOn().isAfter(endOfWeek))
                .count();

        Map<String, Long> response = new HashMap<>();
        response.put("totalTeamMembers", totalTeamMembers);
        response.put("approvedThisWeek", approvedThisWeek);

        return response;
    }
   /** @GetMapping("/{managerId}/meetings")
    public List<Meeting> getManagerMeetings(@PathVariable Long managerId) {
        return meetingService.getMeetingsForManager(managerId);
    } */
   // =====================================================
// ✅ MANAGER → VIEW SCHEDULED MEETINGS
// =====================================================
    @GetMapping("/{managerId}/meetings")
    public List<MeetingResponseDTO> getManagerMeetings(@PathVariable Long managerId) {
        return meetingService.getMeetingsByManager(managerId);
    }

    // =====================================================
// MANAGER → VIEW EMPLOYEE LEAVES
// =====================================================
    @GetMapping("/employee/{employeeId}/leaves")
    public List<LeaveDTO> getEmployeeLeavesForManager(@PathVariable Long employeeId) {
        return leaveService.getLeavesByEmployee(employeeId)
                .stream()
                .map(l -> new LeaveDTO(
                        l.getId(),
                        l.getFromDate(),
                        l.getToDate(),
                        l.getReason(),
                        l.getStatus(),
                        l.getType(),
                        l.getManager() != null ? l.getManager().getName() : "-",
                        l.getEmployee() != null ? l.getEmployee().getName() : "-"
                ))
                .toList();
    }



}
