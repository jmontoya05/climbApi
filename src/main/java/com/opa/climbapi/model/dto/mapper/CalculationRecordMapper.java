package com.opa.climbapi.model.dto.mapper;

import org.springframework.stereotype.Component;
import com.opa.climbapi.model.CalculationRecord;
import com.opa.climbapi.model.dto.out.CalculationRecordResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CalculationRecordMapper {

    private final ItemMapper itemMapper;

    public CalculationRecordResponse mapToCalculationRecordResponse(CalculationRecord calculationRecord) {
        return CalculationRecordResponse.builder()
                .totalCalories(calculationRecord.getTotalCalories())
                .totalWeight(calculationRecord.getTotalWeight())
                .selectedItems(
                        calculationRecord.getSelectedItems().stream()
                                .map(itemMapper::mapToItemResponse)
                                .toList())
                .createdAt(calculationRecord.getCreatedAt())
                .build();
    }
}
