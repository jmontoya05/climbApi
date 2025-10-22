package com.opa.climbapi.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.opa.climbapi.model.dto.in.CalculationRequest;
import com.opa.climbapi.model.dto.out.CalculationResponse;
import com.opa.climbapi.service.ICalculationService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/calculate")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CalculationController {

    private final ICalculationService calculationService;

    @PostMapping
    public ResponseEntity<CalculationResponse> calculateOptimalSet(@Valid @RequestBody CalculationRequest request) {
        return ResponseEntity.ok(calculationService.calculateOptimalSet(request));
    }
}
