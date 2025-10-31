package com.navi.netchargebackend.repository;

import com.navi.netchargebackend.model.NetServicePlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NetServicePlanRepository extends JpaRepository<NetServicePlan, Integer> {

    boolean existsByName(String name);
}