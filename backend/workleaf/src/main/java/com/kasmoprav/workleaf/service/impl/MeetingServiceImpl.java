package com.kasmoprav.workleaf.service.impl;

import com.kasmoprav.workleaf.dto.MeetingResponseDTO;
import com.kasmoprav.workleaf.entity.Meeting;
import com.kasmoprav.workleaf.repository.MeetingRepository;
import com.kasmoprav.workleaf.service.MeetingService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MeetingServiceImpl implements MeetingService {

    private final MeetingRepository meetingRepository;

    public MeetingServiceImpl(MeetingRepository meetingRepository) {
        this.meetingRepository = meetingRepository;
    }

    // =====================================================
    // ✅ SAVE MEETING (with description)
    // =====================================================
    @Override
    public Meeting saveMeeting(Meeting meeting) {
        return meetingRepository.save(meeting);
    }

    // =====================================================
    // ✅ MEETINGS BY MANAGER
    // =====================================================
    @Override
    public List<MeetingResponseDTO> getMeetingsByManager(Long managerId) {
        return meetingRepository.findByManager_Id(managerId)
                .stream()
                .map(MeetingResponseDTO::new)
                .toList();
    }

    // =====================================================
    // ✅ MEETINGS BY EMPLOYEE (Employee Dashboard)
    // =====================================================
    @Override
    public List<MeetingResponseDTO> getMeetingsByEmployee(Long employeeId) {
        return meetingRepository.findByEmployee_Id(employeeId)
                .stream()
                .map(MeetingResponseDTO::new)
                .toList();
    }

    // =====================================================
    // ✅ ADMIN / DEBUG
    // =====================================================
    @Override
    public List<Meeting> getAllMeetings() {
        return meetingRepository.findAll();
    }
}
