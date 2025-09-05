package com.umakant.lostandfoundportalapi.repositories;

import com.umakant.lostandfoundportalapi.model.ItemReporter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ItemReporterRepository extends JpaRepository<ItemReporter, UUID> {
    ItemReporter getItemReporterByReporterId(UUID reporterId);
    Optional<ItemReporter> findByEmail(String email);
}
