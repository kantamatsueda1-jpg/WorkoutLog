package org.example.workoutlog.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.sql.Date;
import java.time.LocalDate;

@Data
@Table("workout_logs")
public class WorkoutLog {
@Id
private int id;
private LocalDate workout_date;
private String exercise_name;
private double weight;
private int reps;
private int sets;
private String memo;
}
