package com.elearning.elearning_backend.common.audit.service;

import com.elearning.elearning_backend.common.audit.entity.AdminAuditLogEntity;
import com.elearning.elearning_backend.common.audit.repository.AdminAuditRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AdminAuditService {

    private final AdminAuditRepository repo;

    public AdminAuditService(AdminAuditRepository repo) {
        this.repo = repo;
    }

    public void log(UUID adminId, String action) {

        AdminAuditLogEntity log = new AdminAuditLogEntity();
        log.setAdminId(adminId);
        log.setAction(action);

        repo.save(log);
    }
}
