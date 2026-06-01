package com.finopsportal.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Entity
@Table(name = "dr_reports")
@Data
public class DRReport extends Auditable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String drillId;

    private String systemName;

    private OffsetDateTime testDate;

    private String rto;

    private String result; // Pass/Fail

    @Column(length = 4000)
    private String observations;

    @ManyToOne
    @JoinColumn(name = "bank_id")
    private Bank bank;
}
