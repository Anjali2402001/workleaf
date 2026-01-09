package com.kasmoprav.workleaf.repository;

import com.kasmoprav.workleaf.entity.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    List<Meeting> findByManager_Id(Long managerId);
    List<Meeting> findByEmployee_Id(Long employeeId);

}
