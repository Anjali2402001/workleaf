package com.kasmoprav.workleaf.controller;

import com.kasmoprav.workleaf.dto.ChangePasswordRequest;
import com.kasmoprav.workleaf.dto.LoginRequest;
import com.kasmoprav.workleaf.dto.LoginResponse;
import com.kasmoprav.workleaf.entity.Employee;
import com.kasmoprav.workleaf.service.EmployeeService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(
        origins = "http://localhost:3000",
        allowCredentials = "true"
)
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private EmployeeService employeeService;

    /*** SESSION-BASED LOGIN */

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request,
            HttpServletRequest httpRequest) {

        // 1️⃣ Authenticate user (Spring Security)
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // 2️⃣ Store auth in Security Context
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 3️⃣ Create HTTP session
        HttpSession session = httpRequest.getSession(true);

        // 4️⃣ Get employee details
        Employee emp = employeeService.getEmployeeByUsername(request.getUsername());

        // 5️⃣ (Optional) store employee in session
        session.setAttribute("EMPLOYEE", emp);

        // 6️⃣ Send response (NO TOKEN)
        return ResponseEntity.ok(
                new LoginResponse(
                        emp.getId(),
                        emp.getEmployeeCode(),
                        emp.getName(),
                        emp.getDepartment(),
                        emp.getRole().name(),
                        "SUCCESS"
                )
        );
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(HttpSession session) {

        Employee emp = (Employee) session.getAttribute("EMPLOYEE");

        if (emp == null) {
            return ResponseEntity.status(401).body("NO_ACTIVE_SESSION");
        }

        return ResponseEntity.ok(
                new LoginResponse(
                        emp.getId(),
                        emp.getEmployeeCode(),
                        emp.getName(),
                        emp.getDepartment(),
                        emp.getRole().name(),
                        "ACTIVE"
                )
        );
    }

    /*** SESSION LOGOUT*/

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return ResponseEntity.ok("LOGOUT_SUCCESS");
    }
    /*** OPTIONAL: Check active session*/

    @GetMapping("/session")
    public ResponseEntity<?> checkSession(HttpSession session) {
        Employee emp = (Employee) session.getAttribute("EMPLOYEE");
        if (emp == null) {
            return ResponseEntity.status(401).body("NO_ACTIVE_SESSION");
        }
        return ResponseEntity.ok(emp);
    }
    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(
            @RequestBody ChangePasswordRequest request,
            HttpSession session) {

        Employee emp = (Employee) session.getAttribute("EMPLOYEE");

        if (emp == null) {
            return ResponseEntity.status(401).body("NO_ACTIVE_SESSION");
        }

        employeeService.changePassword(
                emp.getUsername(),
                request.getOldPassword(),
                request.getNewPassword()
        );

        // 🔐 OPTIONAL: force logout after password change
        session.invalidate();

        return ResponseEntity.ok("PASSWORD_CHANGED_SUCCESSFULLY");
    }


}
