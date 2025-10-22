package com.opa.climbapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.opa.climbapi.model.CalculationRecord;

@Repository
public interface CalculationRecordRepository extends JpaRepository<CalculationRecord, Long> {
}
