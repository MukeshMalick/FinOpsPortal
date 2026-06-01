package com.finopsportal.dto;

import lombok.Data;
import java.time.OffsetDateTime;

@Data
public class ReleaseDto {
    private String releaseId;
    private String applicationName;
    private String version;
    private OffsetDateTime deploymentDate;
    private String status;
    private Long bankId;
}
