package com.navi.netchargebackend.repository;

import com.navi.netchargebackend.model.NetPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NetPaymentRepository extends JpaRepository<NetPayment, Integer> {

    List<NetPayment> findByClientId(Integer clientId);

    List<NetPayment> findByYearAndMonth(Integer year, Integer month);
}