package org.example.workoutlog.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Data
@Table("workout_sessions")
public class WorkoutSession {
    @Id
    private Long sessionId;
    private LocalDate workoutDate;
    private String memo;
}

