package org.example.workoutlog.form;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.sql.Date;
import java.time.LocalDate;

@Data

public class WorkoutForm {

    private LocalDate workout_date;

    @NotBlank(message="トレーニングメニューを選択してください")
    private String exercise_name;

    @NotNull(message="重量を選択してください")
    @PositiveOrZero(message="重量は0以上を入力してください")
    private Double weight;

    @NotNull(message="回数を入力してください")
    @Positive(message="回数は0以上を入力してください")
    private Integer reps;

    @NotNull(message = "セット数を入力してください")
    @Positive(message = "セット数は1以上を入力してください")
    private Integer sets;

    @Size(max = 200, message = "メモは200文字以内で入力してください")
    private String memo;
}
