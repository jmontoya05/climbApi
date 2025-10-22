package com.opa.climbapi.service;

import java.util.List;
import com.opa.climbapi.model.CalculationRecord;
import com.opa.climbapi.model.dto.in.CalculationRequest;
import com.opa.climbapi.model.dto.out.CalculationRecordResponse;

public interface ICalculationRecordService {
    void createCalculationRecord(CalculationRecord calculationRecord);
    List<CalculationRecordResponse> getAllCalculationRecords();
}
