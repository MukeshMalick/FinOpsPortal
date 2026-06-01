package com.finopsportal.dto;

import lombok.Data;

@Data
public class SLADto {
    private String serviceName;
    private String slaTarget;
    private String actualPerformance;
    private boolean breach;
    private String month;
    private Long bankId;
}
