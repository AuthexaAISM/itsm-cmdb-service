package com.itsm.cmdb.rest;

import com.itsm.cmdb.domain.ConfigurationItem;
import com.itsm.cmdb.service.CmdbService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/tenants/{tenantId}/cmdb/cis")
@RequiredArgsConstructor
public class CmdbController {

    private final CmdbService cmdbService;

    @PostMapping
    public ResponseEntity<ConfigurationItem> createCi(
            @PathVariable String tenantId,
            @RequestBody ConfigurationItem ci) {
        return ResponseEntity.ok(cmdbService.createCi(tenantId, ci));
    }

    @GetMapping
    public ResponseEntity<List<ConfigurationItem>> getAllCis(@PathVariable String tenantId) {
        return ResponseEntity.ok(cmdbService.getAllCis(tenantId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConfigurationItem> getCi(
            @PathVariable String tenantId,
            @PathVariable String id) {
        return cmdbService.getCi(id, tenantId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ConfigurationItem> updateStatus(
            @PathVariable String tenantId,
            @PathVariable String id,
            @RequestBody Map<String, String> payload) {
        return ResponseEntity.ok(cmdbService.updateCiStatus(id, tenantId, payload.get("status")));
    }
}
