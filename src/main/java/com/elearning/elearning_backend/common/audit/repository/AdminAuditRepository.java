package com.elearning.elearning_backend.common.audit.repository;

import com.elearning.elearning_backend.common.audit.entity.AdminAuditLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AdminAuditRepository
        extends JpaRepository<AdminAuditLogEntity, UUID> {

    List<AdminAuditLogEntity> findAllByAdminId(UUID adminId);
}
