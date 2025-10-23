package com.opa.climbapi.service.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.opa.climbapi.exception.NotSetAvailableException;
import com.opa.climbapi.model.CalculationRecord;
import com.opa.climbapi.model.Item;
import com.opa.climbapi.model.dto.in.CalculationRequest;
import com.opa.climbapi.model.dto.mapper.ItemMapper;
import com.opa.climbapi.model.dto.out.CalculationResponse;
import com.opa.climbapi.repository.ItemRepository;
import com.opa.climbapi.service.ICalculationRecordService;
import com.opa.climbapi.service.ICalculationService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CalculationService implements ICalculationService {

    private final ItemRepository itemRepository;
    private final ICalculationRecordService calculationRecordService;
    private final ItemMapper itemMapper;

    @Override
    public CalculationResponse calculateOptimalSet(CalculationRequest request) {

        List<Item> items = itemRepository.findAll();

        if (items.isEmpty()) {
            return CalculationResponse.builder()
                    .totalCalories(0.0)
                    .totalWeight(0.0)
                    .selectedItems(List.of())
                    .build();
        }

        double minCalories = request.getMinCalories();
        double maxWeight = request.getMaxWeight();

        List<Item> bestSet = new ArrayList<>();
        double bestWeight = Double.MAX_VALUE;
        double bestCalories = 0;
        int n = items.size();

        for (int mask = 0; mask < (1 << n); mask++) {
            double totalWeight = 0;
            double totalCalories = 0;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    Item item = items.get(i);
                    totalWeight += item.getWeight();
                    totalCalories += item.getCalories();
                }
            }

            if (totalWeight <= maxWeight && totalCalories >= minCalories) {
                if (totalWeight < bestWeight) {
                    bestWeight = totalWeight;
                    bestCalories = totalCalories;
                    bestSet = new ArrayList<>();
                    for (int i = 0; i < n; i++) {
                        if ((mask & (1 << i)) != 0) bestSet.add(items.get(i));
                    }
                }
            }
        }

        if (bestSet.isEmpty()){
            throw new NotSetAvailableException("No valid set found");
        }

        CalculationResponse result = CalculationResponse.builder()
                .totalCalories(bestCalories)
                .totalWeight(bestWeight)
                .selectedItems(
                        bestSet.stream()
                                .map(itemMapper::mapToItemResponse)
                                .toList()
                )
                .build();

        CalculationRecord calculationRecord = CalculationRecord.builder()
                .totalCalories(bestCalories)
                .totalWeight(bestWeight)
                .selectedItems(bestSet)
                .build();

        calculationRecordService.createCalculationRecord(calculationRecord);

        return result;
    }
}
