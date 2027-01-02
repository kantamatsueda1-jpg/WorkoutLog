
package org.example.workoutlog.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.workoutlog.form.WorkoutExerciseForm;
import org.example.workoutlog.form.WorkoutRegistrationForm;
import org.example.workoutlog.form.WorkoutSetForm;
import org.example.workoutlog.service.BodyPartService;
import org.example.workoutlog.service.WorkoutService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class WorkoutLogController {

    private final WorkoutService workoutService;
    private final BodyPartService bodyPartService;

    // ダッシュボード表示
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    // 今日のトレーニング一覧表示
    @GetMapping("/workouts/today")
    public String todayWorkouts(Model model) {

        LocalDate today = LocalDate.now(ZoneId.of("Asia/Tokyo"));

        model.addAttribute("today", today);

        return "today-workouts";
    }

    // 部位別トレーニングメニュー一覧表示
    @GetMapping("/workouts/exercises")
    public String exerciseList(Model model) {

        model.addAttribute(
                "bodyParts",
                bodyPartService.findAllBodyParts()
        );

        model.addAttribute(
                "exercises",
                bodyPartService.findAllExercises()
        );

        return "exercise-list";
    }

    // 選択した種目の記録入力画面表示
    @GetMapping("/workouts/exercises/{exerciseId}")
    public String exerciseForm(
            @PathVariable Long exerciseId,
            Model model) {

        // 今日の日付を設定
        LocalDate today = LocalDate.now(ZoneId.of("Asia/Tokyo"));

        // 登録フォームを初期化
        WorkoutRegistrationForm form = new WorkoutRegistrationForm();
        form.setWorkoutDate(today);

        // 選択した種目を設定
        WorkoutExerciseForm exerciseForm = new WorkoutExerciseForm();
        exerciseForm.setExerciseId(exerciseId);

        // セットを1つ初期化
        WorkoutSetForm setForm = new WorkoutSetForm();
        setForm.setSetNumber(1);

        exerciseForm.setSets(new ArrayList<>(List.of(setForm)));

        form.setExercises(new ArrayList<>(List.of(exerciseForm)));

        // 画面に渡す
        model.addAttribute("workoutRegistrationForm", form);

        // 選択した種目の情報を取得
        model.addAttribute(
                "exercise",
                bodyPartService.findExerciseById(exerciseId)
        );

        return "exercise-form";
    }

    // トレーニング記録登録処理
    @PostMapping("/workouts")
    public String createWorkout(
            @Valid @ModelAttribute("workoutRegistrationForm")
            WorkoutRegistrationForm form,
            BindingResult bindingResult,
            Model model) {

        // バリデーションエラーの場合
        if (bindingResult.hasErrors()) {

            // 入力画面を再表示するため種目情報を取得
            Long exerciseId = form.getExercises().get(0).getExerciseId();

            model.addAttribute(
                    "exercise",
                    bodyPartService.findExerciseById(exerciseId)
            );

            return "exercise-form";
        }

        // 登録処理
        workoutService.registerWorkout(form);

        // 登録後は今日の一覧へ戻る
        return "redirect:/workouts/today";
    }
}
