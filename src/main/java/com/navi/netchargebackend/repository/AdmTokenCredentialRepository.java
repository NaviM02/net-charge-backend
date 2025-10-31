package com.navi.netchargebackend.repository;

import com.navi.netchargebackend.model.AdmTokenCredential;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdmTokenCredentialRepository extends JpaRepository<AdmTokenCredential, Integer> {

    Optional<AdmTokenCredential> findByToken(String token);

    void deleteByUserId(Integer userId);
}