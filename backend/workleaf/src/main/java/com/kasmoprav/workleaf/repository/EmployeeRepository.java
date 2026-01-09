package com.kasmoprav.workleaf.repository;

import com.kasmoprav.workleaf.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.kasmoprav.workleaf.entity.Role;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByEmail(String email);
    Optional<Employee> findByUsername(String username);
    boolean existsByUsername(String username);

    List<Employee> findByRole(Role role);
    List<Employee> findByManagerId(Long managerId);
    long countByManagerId(Long managerId);

}
