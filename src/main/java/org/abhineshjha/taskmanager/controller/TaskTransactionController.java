package org.abhineshjha.taskmanager.controller;

import lombok.RequiredArgsConstructor;
import org.abhineshjha.taskmanager.model.Task;
import org.abhineshjha.taskmanager.service.TaskTransactionalService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tx-tasks")
public class TaskTransactionController {
    private final TaskTransactionalService taskTransactionalService;

    @PostMapping("/atomic")
    public Task atmoicTask(@RequestBody Task task){
         return taskTransactionalService.createTaskAtomic(task);
    }

    @PostMapping("/independent")
    public Task independentTask(@RequestBody Task task){
         return taskTransactionalService.createTaskWithIndependentAudit(task);
    }



}
