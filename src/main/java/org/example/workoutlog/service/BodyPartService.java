package org.example.workoutlog.service;

import lombok.RequiredArgsConstructor;
import org.example.workoutlog.entity.BodyPart;
import org.example.workoutlog.entity.Exercise;
import org.example.workoutlog.repository.BodyPartRepository;
import org.example.workoutlog.repository.ExerciseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BodyPartService {

    private final BodyPartRepository bodyPartRepository;
    private final ExerciseRepository exerciseRepository;

    public List<BodyPart> findAllBodyParts() {
        return (List<BodyPart>) bodyPartRepository.findAll();
    }

    public List<Exercise> findAllExercises() {
        return (List<Exercise>) exerciseRepository.findAll();
    }

    // トレーニングメニューをIDで取得
    public Exercise findExerciseById(Long exerciseId) {
        return exerciseRepository.findById(exerciseId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "トレーニングメニューが見つかりません。ID：" + exerciseId
                ));
    }
}