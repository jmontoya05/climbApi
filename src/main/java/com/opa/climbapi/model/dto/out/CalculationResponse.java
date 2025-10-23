package com.opa.climbapi.model.dto.out;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CalculationResponse {
    @JsonProperty("total_calories")
    private Double totalCalories;
    @JsonProperty("total_weight")
    private Double totalWeight;
    @JsonProperty("selected_items")
    private List<ItemResponse> selectedItems;
}
