package org.example.workoutlog.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.sql.Date;

@Data
@Table("workout_logs")
public class WorkoutLog {
@Id
private int id;
private Date workout_date;
private String exercise_name;
private double weight;
private int reps;
private int sets;
private String memo;
}
