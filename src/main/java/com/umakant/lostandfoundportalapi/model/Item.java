package com.umakant.lostandfoundportalapi.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;

import java.time.Instant;
import java.util.UUID;

@Entity
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID itemId;

    @Column(nullable = false)
    private String itemName;

    @ManyToOne
    @JoinColumn(name = "user_reporter_user_id")
    private ItemReporter userReporter;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private boolean isLost; // true => lost report, false => found report

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemStatus status = ItemStatus.PENDING_APPROVAL;

    private UUID claimantId; // set when claimed

    @CreationTimestamp(source = SourceType.DB)
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    //constructor
    public Item(UUID itemId, String itemName, ItemReporter userReporter, String description, boolean isLost, ItemStatus status, UUID claimantId, Instant createdAt) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.userReporter = userReporter;
        this.description = description;
        this.isLost = isLost;
        this.status = status;
        this.claimantId = claimantId;
        this.createdAt = createdAt;
    }

    //getter and setter
    public Item() {
    }

    public UUID getItemId() {
        return itemId;
    }

    public void setItemId(UUID itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public ItemReporter getUserReporter() {
        return userReporter;
    }

    public void setUserReporter(ItemReporter userReporter) {
        this.userReporter = userReporter;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isLost() {
        return isLost;
    }

    public void setLost(boolean lost) {
        isLost = lost;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }

    public UUID getClaimantId() {
        return claimantId;
    }

    public void setClaimantId(UUID claimantId) {
        this.claimantId = claimantId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
