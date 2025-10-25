package org.abhineshjha.taskmanager.controller;

import lombok.RequiredArgsConstructor;
import org.abhineshjha.taskmanager.model.AuditLog;
import org.abhineshjha.taskmanager.repository.AuditLogRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/audit-logs")
public class AuditLogController {
    private final AuditLogRepository auditLogRepository;

    @GetMapping("getAllLogs")
    public List<AuditLog> getAllLogs(){
        return auditLogRepository.findAll();
    }

    @GetMapping("{id}")
    public AuditLog getLogById(@PathVariable Long id){
        return auditLogRepository.findById(id).orElseThrow(() -> new RuntimeException("Log Not Found!"));
    }
}
