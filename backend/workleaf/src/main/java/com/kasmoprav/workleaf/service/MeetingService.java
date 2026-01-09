package com.kasmoprav.workleaf.service;

import com.kasmoprav.workleaf.dto.MeetingRequestDTO;
import com.kasmoprav.workleaf.dto.MeetingResponseDTO;
import com.kasmoprav.workleaf.entity.Meeting;

import java.util.List;

public interface MeetingService {

    List<Meeting> getAllMeetings();
    List<MeetingResponseDTO> getMeetingsByEmployee(Long employeeId);
    List<MeetingResponseDTO> getMeetingsByManager(Long managerId);
    //List<Meeting> getMeetingsForEmployee(Long employeeId);
    //List<Meeting> getMeetingsForManager(Long managerId);
    Meeting saveMeeting(Meeting meeting);


}
