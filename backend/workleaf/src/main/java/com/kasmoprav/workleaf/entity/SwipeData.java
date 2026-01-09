package com.kasmoprav.workleaf.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "swipes")
public class SwipeData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;

    private LocalDate date;

    private boolean present;  // true = swipe done, false = missing

    public boolean isPresent() {
        return present;
    }

}
