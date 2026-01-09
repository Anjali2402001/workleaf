package com.kasmoprav.workleaf.service;

import com.kasmoprav.workleaf.dto.EmployeeDashboardDTO;
import com.kasmoprav.workleaf.dto.LeaveApprovalDTO;
import com.kasmoprav.workleaf.dto.LeaveDTO;
import com.kasmoprav.workleaf.entity.Leave;

import java.util.List;

public interface LeaveService {

    // Employee actions
    Leave applyLeave(Long employeeId, Leave leave);
    List<Leave> getLeavesByEmployee(Long employeeId);

    // Manager actions (return DTOs for API)
    List<LeaveApprovalDTO> getPendingLeavesForManager(Long managerId);
    List<LeaveApprovalDTO> getApprovedLeavesForManager(Long managerId);

    // Approve/Reject leaves
    Leave approveLeave(Long leaveId);
    Leave rejectLeave(Long leaveId);

    // Dashboard
    EmployeeDashboardDTO getEmployeeDashboard(Long employeeId);

    // Admin / general
    List<Leave> getAllLeaves();        // raw entities
    List<LeaveDTO> getAllLeavesDTO();  // DTOs for API
}
