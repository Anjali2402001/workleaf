package com.kasmoprav.workleaf.controller;

import com.kasmoprav.workleaf.dto.LeaveDTO;
import com.kasmoprav.workleaf.entity.Leave;
import com.kasmoprav.workleaf.service.LeaveService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    // Apply leave
    @PostMapping("/apply/{employeeId}")
    public ResponseEntity<?> applyLeave(
            @PathVariable Long employeeId,
            @RequestBody Leave leave
    ) {
        try {
            Leave savedLeave = leaveService.applyLeave(employeeId, leave);

            // Map to LeaveDTO using safe name values
            LeaveDTO dto = new LeaveDTO(
                    savedLeave.getId(),
                    savedLeave.getFromDate(),
                    savedLeave.getToDate(),
                    savedLeave.getReason(),
                    savedLeave.getStatus(),
                    savedLeave.getType(),
                    savedLeave.getManager() != null ? savedLeave.getManager().getName() : "-",
                    savedLeave.getEmployee() != null ? savedLeave.getEmployee().getName() : "-"
            );

            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Failed to apply leave: " + e.getMessage());
        }
    }

    // Get leaves for a specific employee
    @GetMapping("/employee/{employeeId}")
    public List<LeaveDTO> getLeavesByEmployee(@PathVariable Long employeeId) {
        // Use service to fetch leaves and map to DTO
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

    // Get all leaves (for admin)
    @GetMapping
    public List<LeaveDTO> getAllLeaves() {
        // Use service method that already returns DTOs
        return leaveService.getAllLeavesDTO();
    }
}
