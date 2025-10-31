package com.navi.netchargebackend.repository;

import com.navi.netchargebackend.model.AdmUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AdmUserRepository extends JpaRepository<AdmUser, Integer> {

    Optional<AdmUser> findByUsername(String username);

    boolean existsByUsername(String username);
}