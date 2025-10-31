package com.navi.netchargebackend.repository;

import com.navi.netchargebackend.model.AdmTypology;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdmTypologyRepository extends JpaRepository<AdmTypology, Integer> {

    List<AdmTypology> findByInternalId(Integer internalId);
}