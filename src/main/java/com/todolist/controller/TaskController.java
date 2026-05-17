package com.todolist.controller;


import com.todolist.model.Task;
import com.todolist.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;
    @GetMapping
    public String getAllTask(Model model){
        List<Task> tasks=taskService.getAllTask();
        model.addAttribute("tasks", tasks);
        return "tasks";
    }
    @PostMapping
    public String createTask(@RequestParam String title){
        Task task=new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskService.createTask(task);
        return "redirect:/";
    }
    @GetMapping("/{id}/delete")
    public String deletetask(@PathVariable Long id){
        taskService.deleteTask(id);
        return  "redirect:/";

    }
  @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id){
        taskService.toggleTask(id);
        return  "redirect:/";
  }

}
