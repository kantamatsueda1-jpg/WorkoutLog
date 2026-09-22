package org.example.workoutlog.controller;

import lombok.RequiredArgsConstructor;
import org.example.workoutlog.entity.WorkoutLog;
import org.example.workoutlog.form.WorkoutForm;
import org.example.workoutlog.service.WorkoutLogService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;

import java.util.List;


@Controller
@RequiredArgsConstructor
public class WorkoutLogController {
    private final WorkoutLogService service;
//ダッシュボードを表示
@GetMapping("/dashboard")
    public String dashboard(){

    return "dashboard";
}
//登録フォーム表示
@GetMapping("/show-regist-form")
    public String showRegistForm(Model model){

    model.addAttribute("workoutForm", new WorkoutLog());

    return "regist-form";
    }

//記録登録処理
@PostMapping("/workouts")
  public String createWorkout(@ModelAttribute WorkoutForm form) {

    // DTO → Entity
    WorkoutLog log = new WorkoutLog();
    log.setWorkout_date(form.getWorkout_date());
    log.setExercise_name(form.getExercise_name());
    log.setWeight(form.getWeight());
    log.setReps(form.getReps());
    log.setSets(form.getSets());
    log.setMemo(form.getMemo());
    // Serviceに渡す
    service.regist(log);

    return "redirect:/logs";
    }
  //トレーニング記録一覧を表示
@GetMapping("/logs")
    public String logs(Model model){
    //DBから登録済みの記録をSELECTする
    List<WorkoutLog> workouts = service.findAll();

    model.addAttribute("workouts", workouts);


    return "logs";
}

@GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model){

    WorkoutLog log = service.findById(id);
    model.addAttribute("id",id);
    return "edit-form";
}

}
