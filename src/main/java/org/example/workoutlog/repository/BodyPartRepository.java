package org.example.workoutlog.repository;

import org.example.workoutlog.entity.BodyPart;
import org.springframework.data.repository.CrudRepository;

public interface BodyPartRepository
        extends CrudRepository<BodyPart, Long> {
}