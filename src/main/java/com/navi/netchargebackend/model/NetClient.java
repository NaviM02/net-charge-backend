package com.navi.netchargebackend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "net_client")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NetClient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "client_id")
    private Integer id;

    @Column(name = "hash_id", nullable = false, unique = true, length = 36)
    private String hashId;

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Column(nullable = false, length = 255)
    private String address;

    @Column(name = "phone_number", length = 25)
    private String phoneNumber;

    @Column(name = "installation_date", nullable = false)
    private LocalDate installationDate;

    @Column(name = "due_day", nullable = false)
    private Integer dueDay;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_id", nullable = false)
    private NetServicePlan plan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tp_status", nullable = false)
    private AdmTypology tpStatus;

    @Column(name = "entry_date", nullable = false)
    private LocalDate entryDate;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NetPayment> payments;
}
