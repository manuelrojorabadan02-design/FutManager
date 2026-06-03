package com.futmanager.dto;

public class TestResultDTO {

    private String className;
    private String testName;
    private String status;
    private String message;

    public TestResultDTO() {
    }

    public TestResultDTO(String className, String testName, String status, String message) {
        this.className = className;
        this.testName = testName;
        this.status = status;
        this.message = message;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
