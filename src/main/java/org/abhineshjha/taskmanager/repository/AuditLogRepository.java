package org.abhineshjha.taskmanager.repository;

import org.abhineshjha.taskmanager.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog,Long> {
}
