package com.navi.netchargebackend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "adm_typology")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdmTypology {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "typology_id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_typology_id")
    private AdmTypology parent;

    @Column(nullable = false, length = 75)
    private String description;

    @Column(name = "internal_id", nullable = false)
    private Integer internalId;

    @Column(name = "value_1", length = 75)
    private String value1;

    @Column(name = "value_2", length = 75)
    private String value2;
}
