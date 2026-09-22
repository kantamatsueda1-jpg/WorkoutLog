package org.example.workoutlog.service;

import org.example.workoutlog.entity.WorkoutLog;

import java.util.List;
import java.util.Optional;

public interface WorkoutLogService {

     void regist(WorkoutLog log);
     List<WorkoutLog> findAll();
     WorkoutLog findById(int id);
}
