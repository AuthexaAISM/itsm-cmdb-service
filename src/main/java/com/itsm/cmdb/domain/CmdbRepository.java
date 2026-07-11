package com.itsm.cmdb.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CmdbRepository extends JpaRepository<ConfigurationItem, String> {
    List<ConfigurationItem> findByTenantId(String tenantId);
    Optional<ConfigurationItem> findByIdAndTenantId(String id, String tenantId);
}
