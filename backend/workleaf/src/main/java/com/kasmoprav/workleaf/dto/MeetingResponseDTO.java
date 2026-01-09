package com.kasmoprav.workleaf.dto;

import com.kasmoprav.workleaf.entity.Meeting;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class MeetingResponseDTO {

    private Long id;
    private String employeeName;
    private String managerName;
    private LocalDate meetingDate;
    private LocalTime meetingTime;
    private String message;

    public MeetingResponseDTO(Meeting meeting) {
        this.id = meeting.getId();
        this.employeeName = meeting.getEmployee().getName();
        this.managerName = meeting.getManager().getName();
        this.meetingDate = meeting.getMeetingDate();
        this.meetingTime = meeting.getMeetingTime();
        this.message = meeting.getMessage();
    }
}
