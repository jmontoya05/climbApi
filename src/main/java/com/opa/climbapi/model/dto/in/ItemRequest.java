package com.opa.climbapi.model.dto.in;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ItemRequest {
    @NotBlank(message = "Element name must not be blank")
    @Size(min = 2, message = "Element name must have at least 2 characters")
    private String name;
    @NotNull(message = "Weight must not be null")
    @Positive(message = "Weight must be a positive number")
    private Double weight;
    @NotNull(message = "Calories must not be null")
    @Positive(message = "Calories must be a positive number")
    private Double calories;
}
