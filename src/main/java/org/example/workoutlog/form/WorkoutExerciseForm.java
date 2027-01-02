package org.example.workoutlog.form;

import lombok.Data;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

@Data
public class WorkoutExerciseForm {

    @NotNull
    private Long exerciseId;

    @NotEmpty
    @Valid
    private List<WorkoutSetForm> sets;
}