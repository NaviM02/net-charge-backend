package com.navi.netchargebackend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "adm_user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdmUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer id;

    @Column(name = "hash_id", nullable = false, unique = true, length = 36)
    private String hashId;

    @Column(nullable = false, length = 100)
    private String username;

    @Column(nullable = false, length = 500)
    private String password;

    @Column(name = "require_change_password", nullable = false, length = 1)
    private String requireChangePassword;

    @Column(name = "user_full_name", nullable = false, length = 250)
    private String fullName;

    @Column(name = "recovery_token", length = 500)
    private String recoveryToken;

    @Column(name = "phone_number", nullable = false, length = 25)
    private String phoneNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tp_status", nullable = false)
    private AdmTypology status;

    @Column(name = "entry_date", nullable = false)
    private LocalDate entryDate;

    @Column(name = "pass_update_date")
    private LocalDate passUpdateDate;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "adm_user_role",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<AdmRole> roles;
}
