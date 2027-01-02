package org.example.workoutlog.service;

import lombok.RequiredArgsConstructor;
import org.example.workoutlog.entity.WorkoutSession;
import org.example.workoutlog.entity.WorkoutSessionExercise;
import org.example.workoutlog.entity.WorkoutSet;
import org.example.workoutlog.form.WorkoutExerciseForm;
import org.example.workoutlog.form.WorkoutRegistrationForm;
import org.example.workoutlog.form.WorkoutSetForm;
import org.example.workoutlog.repository.WorkoutSessionExerciseRepository;
import org.example.workoutlog.repository.WorkoutSessionRepository;
import org.example.workoutlog.repository.WorkoutSetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WorkoutService {

    private final WorkoutSessionRepository workoutSessionRepository;
    private final WorkoutSessionExerciseRepository workoutSessionExerciseRepository;
    private final WorkoutSetRepository workoutSetRepository;

    @Transactional
    public void registerWorkout(WorkoutRegistrationForm form) {

        // ① トレーニング日を登録
        WorkoutSession session = new WorkoutSession();
        session.setWorkoutDate(form.getWorkoutDate());
        session.setMemo(form.getMemo());
        //DBに登録したSessionを保持
        WorkoutSession savedSession =
                workoutSessionRepository.save(session);

        // ② 種目を登録
        int displayOrder = 1;

        for (WorkoutExerciseForm exerciseForm : form.getExercises()) {

            WorkoutSessionExercise sessionExercise =
                    new WorkoutSessionExercise();

            sessionExercise.setSessionId(savedSession.getSessionId());
            sessionExercise.setExerciseId(exerciseForm.getExerciseId());
            sessionExercise.setDisplayOrder(displayOrder++);

            WorkoutSessionExercise savedExercise =
                    workoutSessionExerciseRepository.save(sessionExercise);

            // ③ セットを登録
            for (WorkoutSetForm setForm : exerciseForm.getSets()) {

                WorkoutSet workoutSet = new WorkoutSet();

                workoutSet.setSessionExerciseId(
                        savedExercise.getSessionExerciseId());

                workoutSet.setSetNumber(setForm.getSetNumber());
                workoutSet.setWeight(setForm.getWeight());
                workoutSet.setReps(setForm.getReps());

                workoutSetRepository.save(workoutSet);
            }
        }
    }
}