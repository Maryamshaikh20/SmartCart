
package com.smartcart;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CartHistory {

    private String[] activities;
    private int size;

    private static final int CAPACITY = 200;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public CartHistory() {
        activities = new String[CAPACITY];
        size = 0;
    }

    // Record cart activity
    public void recordActivity(String activity) {

        if (activity == null || activity.trim().isEmpty()) {
            return;
        }

        // Remove oldest activity when history is full
        if (size == CAPACITY) {

            for (int i = 1; i < size; i++) {
                activities[i - 1] = activities[i];
            }

            size--;
        }

        String timestamp = LocalDateTime.now().format(FORMATTER);

        activities[size] = timestamp + " - " + activity.trim();

        size++;
    }

    // Get all cart activities
    public String[] getActivities() {

        String[] result = new String[size];

        for (int i = 0; i < size; i++) {
            result[i] = activities[i];
        }

        return result;
    }

    // Get latest activity
    public String getLatestActivity() {

        if (size == 0) {
            return "No cart activity available.";
        }

        return activities[size - 1];
    }

    // Get activity count
    public int getActivityCount() {
        return size;
    }

    // Check whether history is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Clear cart history
    public void clearHistory() {

        for (int i = 0; i < size; i++) {
            activities[i] = null;
        }

        size = 0;
    }

    // Generate cart history report
    public String generateReport() {

        if (size == 0) {
            return "No cart history available.";
        }

        StringBuilder report = new StringBuilder();

        report.append("========== CART HISTORY ==========\n");

        for (int i = size - 1; i >= 0; i--) {
            report.append(activities[i]).append("\n");
        }

        report.append("==================================");

        return report.toString();
    }
}
