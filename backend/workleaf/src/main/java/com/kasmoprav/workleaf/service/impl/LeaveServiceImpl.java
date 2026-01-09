package com.kasmoprav.workleaf.service.impl;

import com.kasmoprav.workleaf.dto.EmployeeDashboardDTO;
import com.kasmoprav.workleaf.dto.LeaveApprovalDTO;
import com.kasmoprav.workleaf.dto.LeaveDTO;
import com.kasmoprav.workleaf.entity.Leave;
import com.kasmoprav.workleaf.entity.Employee;
import com.kasmoprav.workleaf.entity.Meeting;
import com.kasmoprav.workleaf.repository.LeaveRepository;
import com.kasmoprav.workleaf.repository.EmployeeRepository;
import com.kasmoprav.workleaf.repository.MeetingRepository;
import com.kasmoprav.workleaf.service.LeaveService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRepository leaveRepository;
    private final EmployeeRepository employeeRepository;
    private final MeetingRepository meetingRepository;

    public LeaveServiceImpl(LeaveRepository leaveRepository,
                            EmployeeRepository employeeRepository,
                            MeetingRepository meetingRepository) {
        this.leaveRepository = leaveRepository;
        this.employeeRepository = employeeRepository;
        this.meetingRepository = meetingRepository;
    }

    @Override
    public Leave applyLeave(Long employeeId, Leave leave) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        if (employee.getManager() == null) {
            throw new RuntimeException("Employee has no manager assigned");
        }

        leave.setEmployee(employee);
        leave.setManager(employee.getManager());
        leave.setStatus("PENDING");
        leave.setAppliedOn(LocalDate.now());

        return leaveRepository.save(leave);
    }

    @Override
    public List<Leave> getLeavesByEmployee(Long employeeId) {
        return leaveRepository.findByEmployee_Id(employeeId);
    }


    @Override
    public List<LeaveApprovalDTO> getPendingLeavesForManager(Long managerId) {
        return leaveRepository.findByManager_IdAndStatus(managerId, "PENDING")
                .stream()
                .map(LeaveApprovalDTO::new)
                .collect(Collectors.toList());
    }

    @Override
    public List<LeaveApprovalDTO> getApprovedLeavesForManager(Long managerId) {
        return leaveRepository.findByManager_IdAndStatus(managerId, "APPROVED")
                .stream()
                .map(LeaveApprovalDTO::new)
                .collect(Collectors.toList());
    }

    @Override
    public Leave approveLeave(Long leaveId) {

        Leave leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        // prevent double approval
        if ("APPROVED".equalsIgnoreCase(leave.getStatus())) {
            return leave;
        }

        Employee employee = leave.getEmployee();

        // calculate leave days (inclusive)
        long days = leave.getFromDate().until(leave.getToDate()).getDays() + 1;

        // safety check
        if (employee.getAvailableLeaves() < days) {
            throw new RuntimeException("Insufficient leave balance");
        }

        // update employee leave balance
        employee.setAvailableLeaves(employee.getAvailableLeaves() - (int) days);
        employee.setLeavesTaken(employee.getLeavesTaken() + (int) days);

        // approve leave
        leave.setStatus("APPROVED");

        employeeRepository.save(employee); // ✅ IMPORTANT
        return leaveRepository.save(leave);
    }


    @Override
    public Leave rejectLeave(Long leaveId) {
        Leave leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
        leave.setStatus("REJECTED");
        return leaveRepository.save(leave);
    }

    @Override
    public List<Leave> getAllLeaves() {
        return leaveRepository.findAll();
    }

    @Override
    public List<LeaveDTO> getAllLeavesDTO() {
        return leaveRepository.findAll()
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
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDashboardDTO getEmployeeDashboard(Long employeeId) {

        final int TOTAL_LEAVES = 15;

        Employee emp = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        List<Leave> allLeaves = leaveRepository.findByEmployee_Id(employeeId);

        // ✅ USED leaves (APPROVED only)
        int usedLeaves = allLeaves.stream()
                .filter(l -> "APPROVED".equalsIgnoreCase(l.getStatus()))
                .mapToInt(l ->
                        (int) (l.getFromDate()
                                .until(l.getToDate())
                                .getDays() + 1)
                )
                .sum();

        int availableLeaves = TOTAL_LEAVES - usedLeaves;
        if (availableLeaves < 0) availableLeaves = 0;

        // ✅ Pending leaves count
        long pendingLeaves = allLeaves.stream()
                .filter(l -> "PENDING".equalsIgnoreCase(l.getStatus()))
                .count();

        // ✅ Convert to DTO
        List<LeaveDTO> leaveDTOs = allLeaves.stream()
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
                .collect(Collectors.toList());

        int missingSwipes = 0;

        return new EmployeeDashboardDTO(
                availableLeaves,
                TOTAL_LEAVES,
                pendingLeaves,
                missingSwipes,
                leaveDTOs
        );
    }

}
