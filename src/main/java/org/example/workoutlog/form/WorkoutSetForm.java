package org.example.workoutlog.form;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Data
public class WorkoutSetForm {

    @NotNull
    @PositiveOrZero
    private Integer setNumber;

    @NotNull
    @PositiveOrZero
    private Double weight;

    @NotNull
    @Positive
    private Integer reps;
}