package com.opa.climbapi.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.opa.climbapi.model.dto.out.CalculationRecordResponse;
import com.opa.climbapi.service.ICalculationRecordService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/history")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CalculationRecordController {

    private final ICalculationRecordService calculationRecordService;

    @GetMapping
    public ResponseEntity<List<CalculationRecordResponse>> getAllCalculationRecords() {
        return ResponseEntity.ok(calculationRecordService.getAllCalculationRecords());
    }
}
