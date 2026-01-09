package com.kasmoprav.workleaf.repository;

import com.kasmoprav.workleaf.entity.Leave;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

    List<Leave> findByEmployee_Id(Long employeeId);

    List<Leave> findByManager_IdAndStatus(Long managerId, String status);

    List<Leave> findByStatus(String status);

    long countByStatus(String status);

    List<Leave> findTop5ByOrderByCreatedAtDesc();
}
