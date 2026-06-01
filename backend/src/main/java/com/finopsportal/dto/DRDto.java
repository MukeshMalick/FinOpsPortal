package com.finopsportal.dto;

import lombok.Data;
import java.time.OffsetDateTime;

@Data
public class DRDto {
    private String drillId;
    private String systemName;
    private OffsetDateTime testDate;
    private String rto;
    private String result;
    private String observations;
    private Long bankId;
}
