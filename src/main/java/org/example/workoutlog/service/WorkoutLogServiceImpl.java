package org.example.workoutlog.service;

import lombok.RequiredArgsConstructor;
import org.example.workoutlog.entity.WorkoutLog;
import org.example.workoutlog.repository.WorkoutLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkoutLogServiceImpl implements WorkoutLogService {

    private final WorkoutLogRepository repository;
    @Override
    public void regist(WorkoutLog log) {
        repository.save(log);
    }

    @Override
    public List<WorkoutLog> findAll() {
        return repository.findAll();
    }
}
