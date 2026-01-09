package com.kasmoprav.workleaf;

import com.kasmoprav.workleaf.config.PasswordEncoderConfig;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.kasmoprav.workleaf.entity.Employee;
import com.kasmoprav.workleaf.entity.Role;
import com.kasmoprav.workleaf.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class WorkLeafApplication {

    public static void main(String[] args) {
        SpringApplication.run(WorkLeafApplication.class, args);
    }

    // ✅ Create default ADMIN user on startup
    @Bean
    CommandLineRunner initAdmin(EmployeeRepository repo, PasswordEncoder passwordEncoder) {
        return args -> {
            if (repo.findByUsername("admin").isEmpty()) {
                Employee admin = new Employee();
                admin.setName("System Admin");
                admin.setUsername("admin");

                // ✅ Use the injected PasswordEncoder
                admin.setPassword(passwordEncoder.encode("admin123"));

                admin.setEmail("admin@workleaf.com");
                admin.setRole(Role.ADMIN);

                admin.setAvailableLeaves(0);
                admin.setLeavesTaken(0);
                admin.setWorkingHours(0);
                admin.setMissingSwipes(0);

                repo.save(admin);
                System.out.println("🔥 Default ADMIN created: username=admin, password=admin123");
            } else {
                System.out.println("✔ ADMIN already exists. Skipping creation.");
            }
        };
    }

}
