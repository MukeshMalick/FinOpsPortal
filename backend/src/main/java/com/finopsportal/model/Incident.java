package com.finopsportal.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Entity
@Table(name = "incidents")
@Data
public class Incident extends Auditable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String incidentId;

    private String title;

    @Column(length = 4000)
    private String description;

    private String severity; // P1/P2/P3

    private String status; // Open/Closed

    private OffsetDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "bank_id")
    private Bank bank;
}
