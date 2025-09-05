package com.umakant.lostandfoundportalapi.dto;

import com.umakant.lostandfoundportalapi.model.ItemReporter;
import com.umakant.lostandfoundportalapi.model.Role;

import java.util.List;
import java.util.UUID;

public class ReporterDTO {

    public static class NewReporter {
        public String name;
        public String email;

        public ItemReporter toEntity() {
            return new ItemReporter(null, name, email, Role.ITEMREPORTER);
        }
    }

    public static class ReporterResponse {
        public UUID reporterId;
        public String name;
        public String email;
        public Role role;

        // constructor
        public ReporterResponse(UUID reporterId, String name, String email, Role role) {
            this.reporterId = reporterId;
            this.name = name;
            this.email = email;
            this.role = role;
        }

        public ReporterResponse() {
        }

        // map entity → DTO
        public static ReporterResponse fromEntity(ItemReporter reporter) {
            return new ReporterResponse(
                    reporter.getReporterId(),
                    reporter.getName(),
                    reporter.getEmail(),
                    reporter.getRole()
            );
        }

        // map list of entities → list of DTOs
        public static List<ReporterResponse> fromEntityList(List<ItemReporter> reporters) {
            return reporters.stream()
                    .map(r -> new ReporterResponse(
                            r.getReporterId(),
                            r.getName(),
                            r.getEmail(),
                            r.getRole()
                    ))
                    .toList();
        }
    }
}
