package com.opa.climbapi.model.dto.out;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ItemResponse {
    private Long id;
    private String name;
    private Double weight;
    private Double calories;
}
