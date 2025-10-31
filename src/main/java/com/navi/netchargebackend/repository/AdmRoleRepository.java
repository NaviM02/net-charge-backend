package com.navi.netchargebackend.repository;

import com.navi.netchargebackend.model.AdmRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdmRoleRepository extends JpaRepository<AdmRole, Integer> {

    Optional<AdmRole> findByName(String name);
}