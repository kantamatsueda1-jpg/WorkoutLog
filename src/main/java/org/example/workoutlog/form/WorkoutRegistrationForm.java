package org.example.workoutlog.form;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class WorkoutRegistrationForm {

    @NotNull
    private LocalDate workoutDate;

    @Size(max = 200)
    private String memo;

    @NotEmpty
    @Valid
    private List<WorkoutExerciseForm> exercises;
}