package com.umakant.lostandfoundportalapi.services.impl;


import com.umakant.lostandfoundportalapi.dto.ReporterDTO;
import com.umakant.lostandfoundportalapi.model.ItemReporter;
import com.umakant.lostandfoundportalapi.repositories.ItemReporterRepository;
import com.umakant.lostandfoundportalapi.services.ReporterService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ReporterServicePostgresImpl implements ReporterService {
    private final ItemReporterRepository itemReporterRepository;

    public ReporterServicePostgresImpl(ItemReporterRepository itemReporterRepository) {
        this.itemReporterRepository = itemReporterRepository;
    }


    @Override
    public ReporterDTO.ReporterResponse register(ReporterDTO.NewReporter request) {
        ItemReporter reporter = request.toEntity();
        ItemReporter saved = itemReporterRepository.save(reporter);
        return ReporterDTO.ReporterResponse.fromEntity(saved);
    }

    @Override
    public ReporterDTO.ReporterResponse getReporterById(UUID reporterId) {
        ItemReporter reporter = itemReporterRepository.findById(reporterId)
                .orElseThrow(() -> new RuntimeException("Reporter not found"));
        return ReporterDTO.ReporterResponse.fromEntity(reporter);
    }

    @Override
    public List<ReporterDTO.ReporterResponse> getAllReporters() {
        return ReporterDTO.ReporterResponse.fromEntityList(itemReporterRepository.findAll());
    }

}
