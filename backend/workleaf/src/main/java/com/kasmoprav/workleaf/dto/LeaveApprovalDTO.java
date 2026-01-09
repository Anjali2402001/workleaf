package com.kasmoprav.workleaf.dto;

import com.kasmoprav.workleaf.entity.Leave;
import java.time.LocalDate;

public class LeaveApprovalDTO {
    private Long id;
    private String employeeName;
    private String type;
    private LocalDate fromDate;
    private LocalDate toDate;

    public LeaveApprovalDTO(Leave leave) {
        this.id = leave.getId();
        this.employeeName = leave.getEmployee() != null ? leave.getEmployee().getName() : "Unknown";
        this.type = leave.getType();
        this.fromDate = leave.getFromDate();
        this.toDate = leave.getToDate();
    }

    // getters and setters
    public Long getId() { return id; }
    public String getEmployeeName() { return employeeName; }
    public String getType() { return type; }
    public LocalDate getFromDate() { return fromDate; }
    public LocalDate getToDate() { return toDate; }
}
