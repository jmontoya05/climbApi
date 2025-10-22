package com.opa.climbapi.service;

import com.opa.climbapi.model.dto.in.CalculationRequest;
import com.opa.climbapi.model.dto.out.CalculationResponse;

public interface ICalculationService {
    CalculationResponse calculateOptimalSet(CalculationRequest request);
}
