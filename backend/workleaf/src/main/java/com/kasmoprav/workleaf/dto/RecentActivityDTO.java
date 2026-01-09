package com.kasmoprav.workleaf.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RecentActivityDTO {
    private Long id;
    private String employeeName;
    private String type;       // e.g., "Leave"
    private String status;     // e.g., "Pending", "Approved"
    private String submittedDate; // formatted date string
}
