package org.example.workoutlog.repository;

import org.example.workoutlog.entity.WorkoutSession;
import org.springframework.data.repository.CrudRepository;

public interface WorkoutSessionRepository extends CrudRepository<WorkoutSession,Long> {
}
