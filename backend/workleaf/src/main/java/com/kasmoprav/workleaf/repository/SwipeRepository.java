package com.kasmoprav.workleaf.repository;

import com.kasmoprav.workleaf.entity.SwipeData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SwipeRepository extends JpaRepository<SwipeData, Long> {

    List<SwipeData> findByEmployeeId(Long employeeId);

    List<SwipeData> findByEmployeeIdAndPresentFalse(Long employeeId);
}
