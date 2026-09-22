package org.example.workoutlog.service;

import lombok.RequiredArgsConstructor;
import org.example.workoutlog.entity.WorkoutLog;
import org.example.workoutlog.repository.WorkoutLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
    @Override
    public WorkoutLog findById(int id){
        Optional<WorkoutLog>  result =  repository.findById(id);
        WorkoutLog log = result.orElseThrow();
        return log;
    }
}
