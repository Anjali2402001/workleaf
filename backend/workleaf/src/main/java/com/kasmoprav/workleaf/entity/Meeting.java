package com.kasmoprav.workleaf.entity;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Entity
@Table(name = "meetings")
public class Meeting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Employee manager;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(nullable = false)
    private LocalDate meetingDate;

    @JsonFormat(pattern = "HH:mm")
    @Column(nullable = false)
    private LocalTime meetingTime;

    // ✅ This stores: "KT on SOME project application"
    @Column(length = 500)
    private String message;

    // getters & setters
}
