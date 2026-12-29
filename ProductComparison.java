
package com.smartcart;

import java.util.Locale;

public class ProductComparison {

    private ProductManager productManager;
    private ReviewManager reviewManager;

    public ProductComparison(
            ProductManager productManager,
            ReviewManager reviewManager) {

        if (productManager == null || reviewManager == null) {
            throw new IllegalArgumentException(
                    "ProductManager and ReviewManager cannot be null."
            );
        }

        this.productManager = productManager;
        this.reviewManager = reviewManager;
    }

    // Compare two products
    public String compareProducts(String firstId, String secondId) {

        if (firstId == null || firstId.trim().isEmpty()
                || secondId == null || secondId.trim().isEmpty()) {
            return "Please enter valid IDs for both products.";
        }

        firstId = firstId.trim();
        secondId = secondId.trim();

        if (firstId.equalsIgnoreCase(secondId)) {
            return "Please select two different products to compare.";
        }

        Product first = productManager.searchProduct(firstId);
        Product second = productManager.searchProduct(secondId);

        if (first == null || second == null) {
            return "One or both products were not found.";
        }

        StringBuilder comparison = new StringBuilder();

        comparison.append("========== PRODUCT COMPARISON ==========\n\n");

        comparison.append("PRODUCT 1: ")
                .append(first.getName()).append("\n");

        comparison.append("Category: ")
                .append(first.getCategory()).append("\n");

        comparison.append("Price: Rs. ")
                .append(String.format(Locale.US, "%.2f", first.getPrice())).append("\n");

        comparison.append("Stock: ")
                .append(first.getStock()).append("\n");

        comparison.append("Average Rating: ")
                .append(String.format(Locale.US, "%.1f",
                        reviewManager.getAverageRating(firstId)))
                .append("/5\n\n");

        comparison.append("PRODUCT 2: ")
                .append(second.getName()).append("\n");

        comparison.append("Category: ")
                .append(second.getCategory()).append("\n");

        comparison.append("Price: Rs. ")
                .append(String.format(Locale.US, "%.2f", second.getPrice())).append("\n");

        comparison.append("Stock: ")
                .append(second.getStock()).append("\n");

        comparison.append("Average Rating: ")
                .append(String.format(Locale.US, "%.1f",
                        reviewManager.getAverageRating(secondId)))
                .append("/5\n\n");

        comparison.append("RESULT:\n");

        if (first.getPrice() < second.getPrice()) {
            comparison.append(first.getName()).append(" is cheaper.\n");
        } else if (second.getPrice() < first.getPrice()) {
            comparison.append(second.getName()).append(" is cheaper.\n");
        } else {
            comparison.append("Both products have the same price.\n");
        }

        comparison.append("========================================");

        return comparison.toString();
    }
}
