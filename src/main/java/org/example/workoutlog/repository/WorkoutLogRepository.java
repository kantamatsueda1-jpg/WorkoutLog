package org.example.workoutlog.repository;


import org.example.workoutlog.entity.WorkoutLog;
import org.springframework.data.repository.ListCrudRepository;
//子のレポジトリは削除予定
public interface WorkoutLogRepository extends ListCrudRepository<WorkoutLog, Integer> {
}
