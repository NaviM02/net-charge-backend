package com.navi.netchargebackend.repository;

import com.navi.netchargebackend.model.NetClient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NetClientRepository extends JpaRepository<NetClient, Integer> {

    List<NetClient> findByPlanId(Integer planId);

    List<NetClient> findByTpStatusInternalId(Integer tpState);
}