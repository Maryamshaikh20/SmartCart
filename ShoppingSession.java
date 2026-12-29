
package com.smartcart;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ShoppingSession {

    private String sessionId;
    private Customer customer;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean active;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public ShoppingSession(String sessionId, Customer customer) {

        if (sessionId == null || sessionId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Session ID cannot be empty."
            );
        }

        this.sessionId = sessionId.trim();
        this.customer = customer;
        this.startTime = LocalDateTime.now();
        this.endTime = null;
        this.active = true;
    }

    // End shopping session
    public void endSession() {

        if (active) {
            endTime = LocalDateTime.now();
            active = false;
        }
    }

    // Check session status
    public boolean isActive() {
        return active;
    }

    public String getSessionId() {
        return sessionId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    // Calculate session duration in minutes
    public long getDurationMinutes() {

        LocalDateTime finishTime = active
                ? LocalDateTime.now()
                : endTime;

        if (finishTime == null) {
            return 0;
        }

        return Duration.between(
            startTime,
            finishTime
        ).toMinutes();
    }

    // Generate session details
    public String getSessionDetails() {

        String customerName = customer == null
                ? "Guest"
                : customer.getName();

        StringBuilder details = new StringBuilder();

        details.append("========== SHOPPING SESSION ==========\n");

        details.append("Session ID: ")
                .append(sessionId).append("\n");

        details.append("Customer: ")
                .append(customerName).append("\n");

        details.append("Start Time: ")
                .append(startTime.format(FORMATTER)).append("\n");

        details.append("Status: ")
                .append(active ? "Active" : "Completed").append("\n");

        if (endTime != null) {
            details.append("End Time: ")
                    .append(endTime.format(FORMATTER)).append("\n");
        }

        details.append("Duration: ")
                .append(getDurationMinutes())
                .append(" minutes\n");

        details.append("======================================");

        return details.toString();
    }
}
