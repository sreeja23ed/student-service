package com.example.studentservice;

import jakarta.validation.constraints.NotBlank;

public class UpdateStatusRequest {

    @NotBlank
    private String status; // active | inactive

    public UpdateStatusRequest() {}

    public UpdateStatusRequest(String status) {
        this.status = status;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
