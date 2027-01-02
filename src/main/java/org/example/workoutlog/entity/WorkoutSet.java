package org.example.workoutlog.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("workout_sets")
public class WorkoutSet {

    @Id
    private Long setId;

    private Long sessionExerciseId;

    private Integer setNumber;

    private Double weight;

    private Integer reps;
}
