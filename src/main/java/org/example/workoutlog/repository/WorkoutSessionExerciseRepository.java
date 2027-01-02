package org.example.workoutlog.repository;

import org.example.workoutlog.entity.WorkoutSessionExercise;
import org.springframework.data.repository.CrudRepository;

public interface WorkoutSessionExerciseRepository extends CrudRepository<WorkoutSessionExercise,Long> {
}
