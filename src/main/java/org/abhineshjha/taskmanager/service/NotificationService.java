package org.abhineshjha.taskmanager.service;

import org.abhineshjha.taskmanager.model.Task;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NotificationService {

    @Async
    public void sendTaskCreated(Task task) {
        log.info("[Notification] Task created: {}", task.getTitle());
    }

    @Async
    public void sendTaskDeleted(Long id) {
        log.info("[Notification] Task deleted: {}", id);
    }
}
