package com.kasmoprav.workleaf.service.impl;

import com.kasmoprav.workleaf.entity.Employee;
import com.kasmoprav.workleaf.repository.EmployeeRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final EmployeeRepository employeeRepository;

    public CustomUserDetailsService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Employee emp = employeeRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found: " + username)
                );

        if (emp.getRole() == null) {
            throw new RuntimeException("Unknown role for user: " + username);
        }

        // ✅ DEBUG LOG (keep for now)
        System.out.println(
                "Logging in user: " + emp.getUsername() +
                        " | Authority: " + emp.getRole().name()
        );

        // ✅ IMPORTANT FIX:
        // Use authorities, NOT roles
        return new User(
                emp.getUsername(),
                emp.getPassword(),
                List.of(new SimpleGrantedAuthority(emp.getRole().name()))
        );
    }
}
