
package com.smartcart;

public class UserDiscountManager {

    private ShoppingCart shoppingCart;
    private DiscountManager discountManager;

    public UserDiscountManager(
            ShoppingCart shoppingCart,
            DiscountManager discountManager) {

        if (shoppingCart == null || discountManager == null) {
            throw new IllegalArgumentException(
                "Manager objects cannot be null."
            );
        }

        this.shoppingCart = shoppingCart;
        this.discountManager = discountManager;
    }

    // Get original cart total
    public double getOriginalTotal() {
        return shoppingCart.getTotal();
    }

    // Calculate discount
    public double calculateDiscount() {

        double total = getOriginalTotal();

        if (total <= 0) {
            return 0;
        }

        return Math.max(0, total - discountManager.calculateFinalAmount(total));
    }

    // Get final payable amount
    public double getFinalAmount() {

        return discountManager.calculateFinalAmount(getOriginalTotal());
    }

    // Generate discount summary
    public String generateDiscountSummary() {

        double original = getOriginalTotal();
        double discount = calculateDiscount();
        double finalAmount = getFinalAmount();

        StringBuilder report = new StringBuilder();

        report.append("========== DISCOUNT SUMMARY ==========\n");
        report.append(String.format("Original Amount: Rs. %.2f%n", original));
        report.append(String.format("Discount: Rs. %.2f%n", discount));
        report.append(String.format("Final Amount: Rs. %.2f%n", finalAmount));
        report.append("======================================");

        return report.toString();
    }
}
