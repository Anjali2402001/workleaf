package com.kasmoprav.workleaf.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "LEAVES")
public class Leave {
    private LocalDate fromDate;
    private LocalDate toDate;
    private LocalDate appliedOn = LocalDate.now();

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "employee_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Employee employee;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "manager_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Employee manager;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "TYPE")
    private String type;

    @Column(name = "REASON")
    private String reason;

    @Column(name="created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Getters and setters (or use Lombok @Data)
    public Long getId() { return id; }
    public Employee getEmployee() { return employee; }
    public String getStatus() { return status; }
    public String getType() { return type; }
    public String getReason() { return reason; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}


