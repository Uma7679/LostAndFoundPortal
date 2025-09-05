package com.umakant.lostandfoundportalapi.services;

import com.umakant.lostandfoundportalapi.dto.ReporterDTO;

import java.util.List;
import java.util.UUID;

public interface ReporterService {
    ReporterDTO.ReporterResponse register(ReporterDTO.NewReporter request);

    ReporterDTO.ReporterResponse getReporterById(UUID reporterId);

    List<ReporterDTO.ReporterResponse> getAllReporters();

}
