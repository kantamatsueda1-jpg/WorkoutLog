package org.example.workoutlog.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("workout_session_exercises")
public class WorkoutSessionExercise {
    @Id
    private Long sessionExerciseId;

    private Long sessionId;

    private Long exerciseId;

    private Integer displayOrder;

}
