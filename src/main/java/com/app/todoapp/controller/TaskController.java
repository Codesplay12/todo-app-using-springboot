package com.app.todoapp.controller;

import com.app.todoapp.Services.TodoServices;
import com.app.todoapp.models.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TaskController {

    private final TodoServices todoServices;

    public TaskController(TodoServices todoServices) {
        this.todoServices = todoServices;
    }


    @GetMapping
    //@RequestMapping()
    public String getTasks(Model model){
        List<Task> tasks = todoServices.getAllTasks();
        model.addAttribute("tasks",tasks);
        return "tasks";
    }

    @PostMapping
    //@RequestMapping()
    public String createTask(@RequestParam String title){
        todoServices.createTask(title);
        return "redirect:/";
    }

    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id){
       todoServices.deleteTask(id);
       return "redirect:/";
    }

    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id){
        todoServices.toggleTask(id);
        return "redirect:/";
    }


}
