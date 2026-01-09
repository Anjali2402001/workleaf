package com.kasmoprav.workleaf.controller;

import com.kasmoprav.workleaf.dto.LeaveApprovalDTO;
import com.kasmoprav.workleaf.entity.Leave;
import com.kasmoprav.workleaf.service.LeaveService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager")
public class ManagerLeaveController {

    private final LeaveService leaveService;

    public ManagerLeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    // 1. Fetch leaves
    @GetMapping("/pending-leaves/{managerId}")
    public List<LeaveApprovalDTO> getPendingLeaves(@PathVariable Long managerId) {
        return leaveService.getPendingLeavesForManager(managerId);
    }

    // 2. Approve a leave
    @PutMapping("/leaves/{id}/approve")
    public Leave approveLeave(@PathVariable("id") Long leaveId) {
        return leaveService.approveLeave(leaveId);
    }

    // 3. Reject a leave
    @PutMapping("/leaves/{id}/reject")
    public Leave rejectLeave(@PathVariable("id") Long leaveId) {
        return leaveService.rejectLeave(leaveId);
    }
}