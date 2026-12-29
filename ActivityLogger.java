
package com.smartcart;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ActivityLogger {

    private String[] activities;
    private int size;
    private final int CAPACITY = 200;

    public ActivityLogger() {
        activities = new String[CAPACITY];
        size = 0;
    }

    // Add activity to log
    public void logActivity(String activity) {

        if (activity == null || activity.trim().isEmpty()) {
            return;
        }

        String time = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        String entry = "[" + time + "] " + activity;

        // If log is full, remove oldest activity
        if (size == CAPACITY) {

            for (int i = 0; i < size - 1; i++) {
                activities[i] = activities[i + 1];
            }

            size--;
        }

        activities[size] = entry;
        size++;
    }

    // Get all activity records
    public String[] getAllActivities() {

        String[] result = new String[size];

        for (int i = 0; i < size; i++) {
            result[i] = activities[i];
        }

        return result;
    }

    // Get latest activity
    public String getLatestActivity() {

        if (size == 0) {
            return "No activities recorded.";
        }

        return activities[size - 1];
    }

    // Get total activity count
    public int getActivityCount() {
        return size;
    }

    // Clear all activities
    public void clearActivities() {

        for (int i = 0; i < size; i++) {
            activities[i] = null;
        }

        size = 0;
    }

    // Generate activity report
    public String generateActivityReport() {

        if (size == 0) {
            return "No activities recorded.";
        }

        StringBuilder report = new StringBuilder();

        report.append("SMART CART ACTIVITY LOG\n");
        report.append("============================\n");

        for (int i = 0; i < size; i++) {
            report.append(activities[i]).append("\n");
        }

        return report.toString();
    }
}
