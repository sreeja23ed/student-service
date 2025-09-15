package com.example.studentservice;

public class UploadResponse {
    private long totalProcessed;
    private long insertedOrUpdated;
    private long invalidRows;

    // Constructor
    public UploadResponse(long totalProcessed, long insertedOrUpdated, long invalidRows) {
        this.totalProcessed = totalProcessed;
        this.insertedOrUpdated = insertedOrUpdated;
        this.invalidRows = invalidRows;
    }

    // Getters & Setters
    public long getTotalProcessed() { return totalProcessed; }
    public void setTotalProcessed(long totalProcessed) { this.totalProcessed = totalProcessed; }

    public long getInsertedOrUpdated() { return insertedOrUpdated; }
    public void setInsertedOrUpdated(long insertedOrUpdated) { this.insertedOrUpdated = insertedOrUpdated; }

    public long getInvalidRows() { return invalidRows; }
    public void setInvalidRows(long invalidRows) { this.invalidRows = invalidRows; }
}
