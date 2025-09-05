package com.umakant.lostandfoundportalapi.model;


import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class ItemReporter {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID reporterId;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;


    @Enumerated(EnumType.STRING)
    private Role role = Role.ITEMREPORTER;

    public ItemReporter(UUID reporterId, String name, String email, Role role) {
        this.reporterId = reporterId;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public ItemReporter() {
    }

    public UUID getReporterId() {
        return reporterId;
    }

    public void setReporterId(UUID reporterId) {
        this.reporterId = reporterId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
