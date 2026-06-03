package com.futmanager.controller;

import com.futmanager.dto.TestSummaryDTO;
import com.futmanager.testresults.TestResultsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test-results")
public class TestResultsController {

    private final TestResultsService testResultsService;

    public TestResultsController(TestResultsService testResultsService) {
        this.testResultsService = testResultsService;
    }

    @GetMapping
    public ResponseEntity<TestSummaryDTO> resultados() {
        return ResponseEntity.ok(testResultsService.leerResultados());
    }
}
