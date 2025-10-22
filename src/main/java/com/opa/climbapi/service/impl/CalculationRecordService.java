package com.opa.climbapi.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.opa.climbapi.model.CalculationRecord;
import com.opa.climbapi.model.dto.mapper.CalculationRecordMapper;
import com.opa.climbapi.model.dto.out.CalculationRecordResponse;
import com.opa.climbapi.repository.CalculationRecordRepository;
import com.opa.climbapi.service.ICalculationRecordService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CalculationRecordService implements ICalculationRecordService {

    private final CalculationRecordRepository calculationRecordRepository;
    private final CalculationRecordMapper calculationRecordMapper;

    @Override
    public void createCalculationRecord(CalculationRecord calculationRecord) {
        calculationRecordRepository.save(calculationRecord);
    }

    @Override
    public List<CalculationRecordResponse> getAllCalculationRecords() {
        return calculationRecordRepository.findAll().stream()
                .map(calculationRecordMapper::mapToCalculationRecordResponse)
                .toList();
    }
}
