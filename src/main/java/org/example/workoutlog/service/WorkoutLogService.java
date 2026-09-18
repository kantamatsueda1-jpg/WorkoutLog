package org.example.workoutlog.service;

import org.example.workoutlog.entity.WorkoutLog;

import java.util.List;

public interface WorkoutLogService {

     void regist(WorkoutLog log);
     List<WorkoutLog> findAll();
}
