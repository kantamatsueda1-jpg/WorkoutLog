package org.example.workoutlog.controller;

import org.example.workoutlog.form.WorkoutForm;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WorkoutLogController {

@GetMapping("/dashboard")
    public String dashboard(){

    return "dashboard";
}

@GetMapping("/show-regist-form")
    public String showRegistForm(){
    return "regist-form";
    }

//ここはまだ作り途中
@PostMapping("/workouts")
  public String createWorkout(WorkoutForm form) {

        // DTO → Entity
        // Serviceに渡す
    return "redirect:/workouts";
    }

}
