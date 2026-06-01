package com.finopsportal.dto;

import lombok.Data;
import java.time.OffsetDateTime;

@Data
public class IncidentDto {
    private String incidentId;
    private String title;
    private String description;
    private String severity;
    private String status;
    private OffsetDateTime createdDate;
    private Long bankId;
}
