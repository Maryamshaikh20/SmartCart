
package com.smartcart;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProductSearchHistory {

    private String[] searchedProductIds;
    private String[] searchDates;

    private int size;

    private static final int CAPACITY = 100;

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public ProductSearchHistory() {

        searchedProductIds = new String[CAPACITY];
        searchDates = new String[CAPACITY];

        size = 0;
    }

    // Record a product search
    public void recordSearch(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return;
        }

        productId = productId.trim();

        String date = LocalDateTime.now().format(DATE_FORMAT);

        // Remove oldest search when history is full
        if (size == CAPACITY) {

            for (int i = 1; i < size; i++) {
                searchedProductIds[i - 1] = searchedProductIds[i];
                searchDates[i - 1] = searchDates[i];
            }

            size--;
        }

        searchedProductIds[size] = productId;
        searchDates[size] = date;

        size++;
    }

    // Get recently searched product IDs
    public String[] getSearchHistory() {

        String[] result = new String[size];

        for (int i = 0; i < size; i++) {
            result[i] = searchedProductIds[size - 1 - i];
        }

        return result;
    }

    // Get total searches
    public int getSearchCount() {
        return size;
    }

    // Get latest searched product
    public String getLatestSearch() {

        if (size == 0) {
            return null;
        }

        return searchedProductIds[size - 1];
    }

    // Clear search history
    public void clearHistory() {

        for (int i = 0; i < size; i++) {
            searchedProductIds[i] = null;
            searchDates[i] = null;
        }

        size = 0;
    }

    // Generate search history report
    public String generateReport() {

        if (size == 0) {
            return "No search history available.";
        }

        StringBuilder report = new StringBuilder();

        report.append("========== SEARCH HISTORY ==========\n");

        for (int i = size - 1; i >= 0; i--) {

            report.append(searchedProductIds[i])
                    .append(" | ")
                    .append(searchDates[i])
                    .append("\n");
        }

        report.append("====================================");

        return report.toString();
    }
}
