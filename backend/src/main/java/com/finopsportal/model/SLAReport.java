package com.finopsportal.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "sla_reports")
@Data
public class SLAReport extends Auditable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;

    private String slaTarget;

    private String actualPerformance;

    private boolean breach;

    private String month;

    @ManyToOne
    @JoinColumn(name = "bank_id")
    private Bank bank;
}
