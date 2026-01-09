package com.kasmoprav.workleaf.dto;

import com.kasmoprav.workleaf.entity.Role;
import lombok.Data;

@Data
public class RegisterEmployeeRequest {
    private String name;
    private String email;
    private String username;
    private String password;
    private String department;
    private Role role;
    private Long managerId;   // 👈 THIS WAS MISSING
}
