package org.example.controller;

import org.example.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private List<TaskItem> taskList = new ArrayList<>();
    public TaskController(){
        taskList.add(new TaskItem("1", "Hoc Java", null, "High"));
        taskList.add(new TaskItem("2", "Hoc Spring Boot", null, "Medium"));
    }
    @GetMapping
    public String listTasks(Model model){
        model.addAttribute("tasks", taskList);
        return "task-list";
    }
    @GetMapping("/add")
    public String addTask(Model model){
        model.addAttribute("task", new TaskItem());
        return "task-form";
    }
}
