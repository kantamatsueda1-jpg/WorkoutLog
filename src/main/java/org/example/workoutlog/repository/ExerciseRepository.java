package org.example.workoutlog.repository;

import org.example.workoutlog.entity.Exercise;
import org.springframework.data.repository.CrudRepository;

public interface ExerciseRepository extends CrudRepository<Exercise, Long> {

}