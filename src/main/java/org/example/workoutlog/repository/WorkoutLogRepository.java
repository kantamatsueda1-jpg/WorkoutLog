package org.example.workoutlog.repository;


import org.example.workoutlog.entity.WorkoutLog;
import org.springframework.data.repository.ListCrudRepository;

public interface WorkoutLogRepository extends ListCrudRepository<WorkoutLog, Integer> {
}
