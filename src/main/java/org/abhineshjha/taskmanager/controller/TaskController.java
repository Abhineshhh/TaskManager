package org.abhineshjha.taskmanager.controller;

import lombok.RequiredArgsConstructor;
import org.abhineshjha.taskmanager.model.Task;
import org.abhineshjha.taskmanager.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task-manager/")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;


    @PostMapping
    public Task createTask(@RequestBody Task task){
        return taskService.createTask(task);
    }

    @GetMapping("getAllTasks")
    public List<Task> getAllTasks(){
        return taskService.getAllTasks();

    }

    @PutMapping("{id}")
    public Task updateTask(@RequestBody Task task,
                           @PathVariable Long id){
        return taskService.updateTask(id,task);
    }

    @DeleteMapping("{id}")
    public void deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
    }
}
