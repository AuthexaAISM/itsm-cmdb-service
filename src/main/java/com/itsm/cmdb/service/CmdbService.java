package com.itsm.cmdb.service;

import com.itsm.cmdb.domain.ConfigurationItem;
import com.itsm.cmdb.domain.CmdbRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CmdbService {

    private final CmdbRepository cmdbRepository;

    @Transactional
    public ConfigurationItem createCi(String tenantId, ConfigurationItem ci) {
        ci.setTenantId(tenantId);
        return cmdbRepository.save(ci);
    }

    public List<ConfigurationItem> getAllCis(String tenantId) {
        return cmdbRepository.findByTenantId(tenantId);
    }

    public Optional<ConfigurationItem> getCi(String id, String tenantId) {
        return cmdbRepository.findByIdAndTenantId(id, tenantId);
    }

    @Transactional
    public ConfigurationItem updateCiStatus(String id, String tenantId, String status) {
        ConfigurationItem ci = getCi(id, tenantId)
                .orElseThrow(() -> new RuntimeException("CI not found"));
        ci.setStatus(status);
        return cmdbRepository.save(ci);
    }
}
