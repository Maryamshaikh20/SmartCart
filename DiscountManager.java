
package com.smartcart;

public class DiscountManager {

    private double discountPercentage;
    private double minimumPurchaseAmount;

    public DiscountManager() {
        discountPercentage = 0;
        minimumPurchaseAmount = 0;
    }

    // Apply percentage discount
    public double calculatePercentageDiscount(
            double amount, double percentage) {

        if (amount < 0 || percentage < 0 || percentage > 100) {
            return 0;
        }

        return amount * percentage / 100;
    }

    // Apply fixed amount discount
    public double calculateFixedDiscount(
            double amount, double discount) {

        if (amount < 0 || discount < 0) {
            return 0;
        }

        return Math.min(amount, discount);
    }

    // Calculate bulk purchase discount
    public double calculateBulkDiscount(
            double amount, int totalItems) {

        if (amount <= 0 || totalItems < 3) {
            return 0;
        }

        return calculatePercentageDiscount(amount, 10);
    }

    // Set discount percentage
    public void setDiscountPercentage(double percentage) {

        if (percentage >= 0 && percentage <= 100) {
            discountPercentage = percentage;
        }
    }

    // Set minimum purchase amount
    public void setMinimumPurchaseAmount(double amount) {

        if (amount >= 0) {
            minimumPurchaseAmount = amount;
        }
    }

    // Calculate final amount after discount
    public double calculateFinalAmount(double totalAmount) {

        if (totalAmount < 0) {
            return 0;
        }

        if (totalAmount >= minimumPurchaseAmount) {

            double discount = calculatePercentageDiscount(
                    totalAmount, discountPercentage);

            return totalAmount - discount;
        }

        return totalAmount;
    }

    // Get current discount percentage
    public double getDiscountPercentage() {
        return discountPercentage;
    }

    // Get minimum purchase amount
    public double getMinimumPurchaseAmount() {
        return minimumPurchaseAmount;
    }
}
