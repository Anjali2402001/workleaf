package com.kasmoprav.workleaf.dto;

import java.time.LocalDate;

public class LeaveDTO {

    private Long id;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String reason;
    private String status;
    private String type;
    private String managerName;
    private String employeeName;

    // ✅ REQUIRED constructor (matches service usage)
    public LeaveDTO(Long id,
                    LocalDate fromDate,
                    LocalDate toDate,
                    String reason,
                    String status,
                    String type,
                    String managerName,
                    String employeeName){
        this.id = id;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.reason = reason;
        this.status = status;
        this.type = type;
        this.managerName = managerName;
        this.employeeName = employeeName;
    }

    // Getters only (DTO best practice)
    public Long getId() { return id; }
    public LocalDate getFromDate() { return fromDate; }
    public LocalDate getToDate() { return toDate; }
    public String getReason() { return reason; }
    public String getStatus() { return status; }
    public String getType() { return type; }
    public String getManagerName() { return managerName; }
    public String getEmployeeName() { return employeeName; }
}
