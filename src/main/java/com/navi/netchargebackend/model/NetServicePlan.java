package com.navi.netchargebackend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "net_service_plan")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NetServicePlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "plan_id")
    private Integer id;

    @Column(name = "hash_id", nullable = false, unique = true, length = 36)
    private String hashId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 250)
    private String description;

    @Column(name = "monthly_cost", nullable = false)
    private Double monthlyCost;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tp_status", nullable = false)
    private AdmTypology status;

    @Column(name = "entry_date", nullable = false)
    private LocalDate entryDate;
}
