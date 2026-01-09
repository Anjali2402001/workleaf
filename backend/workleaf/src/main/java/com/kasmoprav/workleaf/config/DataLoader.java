package com.kasmoprav.workleaf.config;

import com.kasmoprav.workleaf.entity.Employee;
import com.kasmoprav.workleaf.entity.Role;
import com.kasmoprav.workleaf.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;  // ✅ Inject PasswordEncoder
    @Value("${app.default.admin.password:admin123}")
    private String adminPassword;

    public DataLoader(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        if (!employeeRepository.existsByUsername("admin")) {

            Employee admin = new Employee();
            admin.setName("Admin User");
            admin.setUsername("admin");

            // ✅ Encode the default password
            admin.setPassword(passwordEncoder.encode(adminPassword));

            admin.setEmail("admin@gmail.com");
            admin.setRole(Role.ADMIN);
            admin.setAvailableLeaves(0);
            admin.setLeavesTaken(0);
            admin.setWorkingHours(0);

            employeeRepository.save(admin);

            System.out.println("✔ Default ADMIN user created with encrypted password!");
        }
    }

}
