
package com.smartcart;

import java.util.Locale;

public class DiscountReport {

    private DiscountManager discountManager;

    public DiscountReport(DiscountManager discountManager) {

        if (discountManager == null) {
            throw new IllegalArgumentException("DiscountManager cannot be null.");
        }

        this.discountManager = discountManager;
    }

    // Calculate discount amount
    public double getDiscountAmount(double totalAmount) {

        if (totalAmount <= 0) {
            return 0;
        }

        double finalAmount =
                discountManager.calculateFinalAmount(totalAmount);

        return Math.max(0, totalAmount - finalAmount);
    }

    // Get final amount after discount
    public double getFinalAmount(double totalAmount) {

        if (totalAmount <= 0) {
            return 0;
        }

        return discountManager.calculateFinalAmount(totalAmount);
    }

    // Check whether discount is available
    public boolean hasDiscount(double totalAmount) {

        if (totalAmount <= 0) {
            return false;
        }

        return totalAmount >= discountManager.getMinimumPurchaseAmount()
                && discountManager.getDiscountPercentage() > 0;
    }

    // Generate discount report
    public String generateReport(double totalAmount) {

        if (totalAmount <= 0) {
            return "Please enter a valid purchase amount.";
        }

        double discount = getDiscountAmount(totalAmount);
        double finalAmount = getFinalAmount(totalAmount);

        StringBuilder report = new StringBuilder();

        report.append("========== DISCOUNT REPORT ==========\n");

        report.append("Original Amount: Rs. ")
                .append(String.format(Locale.US, "%.2f", totalAmount))
                .append("\n");

        report.append("Discount: Rs. ")
                .append(String.format(Locale.US, "%.2f", discount))
                .append("\n");

        report.append("Final Amount: Rs. ")
                .append(String.format(Locale.US, "%.2f", finalAmount))
                .append("\n");

        report.append("Savings: Rs. ")
                .append(String.format(Locale.US, "%.2f", discount))
                .append("\n");

        report.append("Discount Applied: ")
                .append(discount > 0 ? "Yes" : "No")
                .append("\n");

        report.append("=====================================");

        return report.toString();
    }
}
