package org.example.workoutlog.repository;

import org.example.workoutlog.entity.WorkoutSet;
import org.springframework.data.repository.CrudRepository;

public interface WorkoutSetRepository extends CrudRepository<WorkoutSet,Long> {
}
