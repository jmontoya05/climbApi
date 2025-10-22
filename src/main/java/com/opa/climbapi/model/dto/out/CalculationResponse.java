package com.opa.climbapi.model.dto.out;

import java.util.List;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CalculationResponse {
    private Double totalCalories;
    private Double totalWeight;
    private List<ItemResponse> selectedItems;
}
