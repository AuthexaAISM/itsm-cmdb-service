package com.itsm.cmdb.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

import java.time.LocalDateTime;

@Entity
@Table(name = "configuration_items")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FilterDef(name = "tenantFilter", parameters = {@ParamDef(name = "tenantId", type = String.class)})
@Filter(name = "tenantFilter", condition = "tenant_id = :tenantId")
public class ConfigurationItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(unique = true, nullable = false)
    private String ciId; // External facing ID e.g., SRV-1001

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String type; // SERVER, APPLICATION, DATABASE, NETWORK, SERVICE

    private String status; // ACTIVE, INACTIVE, RETIRED

    private String environment; // PROD, STAGING, DEV

    private String owner;

    @Column(length = 4000)
    private String attributes; // JSON string for arbitrary attributes

    private LocalDateTime lastDiscovered;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = "ACTIVE";
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
