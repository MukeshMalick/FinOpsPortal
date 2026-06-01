package com.finopsportal.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Entity
@Table(name = "releases")
@Data
public class ReleaseRecord extends Auditable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String releaseId;

    private String applicationName;

    private String version;

    private OffsetDateTime deploymentDate;

    private String status; // Success/Failed

    @ManyToOne
    @JoinColumn(name = "bank_id")
    private Bank bank;
}
