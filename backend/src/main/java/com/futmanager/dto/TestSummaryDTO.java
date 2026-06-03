package com.futmanager.dto;

import java.util.ArrayList;
import java.util.List;

public class TestSummaryDTO {

    private int totalTests;
    private int passed;
    private int failed;
    private int skipped;
    private String message;
    private List<TestResultDTO> tests = new ArrayList<>();

    public int getTotalTests() {
        return totalTests;
    }

    public void setTotalTests(int totalTests) {
        this.totalTests = totalTests;
    }

    public int getPassed() {
        return passed;
    }

    public void setPassed(int passed) {
        this.passed = passed;
    }

    public int getFailed() {
        return failed;
    }

    public void setFailed(int failed) {
        this.failed = failed;
    }

    public int getSkipped() {
        return skipped;
    }

    public void setSkipped(int skipped) {
        this.skipped = skipped;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<TestResultDTO> getTests() {
        return tests;
    }

    public void setTests(List<TestResultDTO> tests) {
        this.tests = tests;
    }
}
