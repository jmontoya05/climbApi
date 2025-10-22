package com.opa.climbapi.model.dto.in;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CalculationRequest {
    @NotNull(message = "Max weight must not be null")
    @Positive(message = "Max weight must be a positive number")
    @JsonProperty("max_weight")
    private Double maxWeight;
    @NotNull(message = "Min calories must not be null")
    @Positive(message = "Min calories must be a positive number")
    @JsonProperty("min_calories")
    private Double minCalories;
}
