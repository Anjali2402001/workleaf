package com.kasmoprav.workleaf.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class MeetingRequestDTO {
    private Long managerId;
    private Long employeeId;
    private LocalDate meetingDate;
    private LocalTime meetingTime;
    private String message;
}
