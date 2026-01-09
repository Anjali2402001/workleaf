package com.kasmoprav.workleaf.controller;

import com.kasmoprav.workleaf.dto.MeetingRequestDTO;
import com.kasmoprav.workleaf.dto.MeetingResponseDTO;
import com.kasmoprav.workleaf.entity.Employee;
import com.kasmoprav.workleaf.entity.Meeting;
import com.kasmoprav.workleaf.repository.EmployeeRepository;
import com.kasmoprav.workleaf.service.MeetingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager/meetings")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class MeetingController {

    private final MeetingService meetingService;
    private final EmployeeRepository employeeRepository;

    public MeetingController(MeetingService meetingService,
                             EmployeeRepository employeeRepository) {
        this.meetingService = meetingService;
        this.employeeRepository = employeeRepository;
    }

    // =========================================================
    // ✅ Schedule a meeting (SAVE DESCRIPTION)
    // =========================================================
    @PostMapping("/schedule")
    public MeetingResponseDTO scheduleMeeting(@RequestBody MeetingRequestDTO dto) {

        Employee manager = employeeRepository
                .findById(dto.getManagerId())
                .orElseThrow(() -> new RuntimeException("Manager not found"));

        Employee employee = employeeRepository
                .findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Meeting meeting = new Meeting();
        meeting.setManager(manager);
        meeting.setEmployee(employee);
        meeting.setMeetingDate(dto.getMeetingDate());
        meeting.setMeetingTime(dto.getMeetingTime());

        // ✅ THIS IS THE MEETING DESCRIPTION
        meeting.setMessage(dto.getMessage());

        Meeting savedMeeting = meetingService.saveMeeting(meeting);

        return new MeetingResponseDTO(savedMeeting);
    }

    // =========================================================
    // ✅ Get meetings scheduled by MANAGER
    // =========================================================
    @GetMapping("/manager/{managerId}")
    public List<MeetingResponseDTO> getMeetingsByManager(
            @PathVariable Long managerId) {

        return meetingService.getMeetingsByManager(managerId);
    }

    // =========================================================
    // ✅ Get meetings for EMPLOYEE (Employee Dashboard)
    // =========================================================
    @GetMapping("/employee/{employeeId}")
    public List<MeetingResponseDTO> getMeetingsByEmployee(
            @PathVariable Long employeeId) {

        return meetingService.getMeetingsByEmployee(employeeId);
    }

    // =========================================================
    // (Optional) Admin / Debug
    // =========================================================
    @GetMapping("/all")
    public List<Meeting> getAllMeetings() {
        return meetingService.getAllMeetings();
    }
}
