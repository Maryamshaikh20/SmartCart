
package com.smartcart;

public class UserPurchaseHistoryManager {

    private PurchaseHistory purchaseHistory;

    public UserPurchaseHistoryManager(PurchaseHistory purchaseHistory) {

        if (purchaseHistory == null) {
            throw new IllegalArgumentException(
                "PurchaseHistory cannot be null."
            );
        }

        this.purchaseHistory = purchaseHistory;
    }

    // Get all purchased products
    public Product[] getPurchasedProducts() {
        return purchaseHistory.getPurchasedProducts();
    }

    // Get purchase count of a product
    public int getPurchaseCount(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return 0;
        }

        return purchaseHistory.getPurchaseCount(productId.trim());
    }

    // Get most purchased products
    public Product[] getMostPurchasedProducts() {
        return purchaseHistory.getMostPurchasedProducts();
    }

    // Get total different products purchased
    public int getTotalPurchasedProducts() {
        return purchaseHistory.getSize();
    }

    // Check purchase history
    public boolean hasPurchaseHistory() {
        return !purchaseHistory.isEmpty();
    }

    // Clear purchase history
    public void clearHistory() {
        purchaseHistory.clearHistory();
    }

    // Generate purchase history report
    public String generateReport() {

        StringBuilder report = new StringBuilder();

        report.append("========== PURCHASE HISTORY ==========\n");

        Product[] products = getPurchasedProducts();

        if (products == null || products.length == 0) {
            report.append("No purchase history available.\n");
            return report.toString();
        }

        for (Product product : products) {

            if (product != null) {

                report.append("Product: ")
                      .append(product.getName())
                      .append("\n");

                report.append("Product ID: ")
                      .append(product.getId())
                      .append("\n");

                report.append("Purchase Count: ")
                      .append(getPurchaseCount(product.getId()))
                      .append("\n");

                report.append("--------------------------------------\n");
            }
        }

        report.append("Total Different Products: ")
              .append(getTotalPurchasedProducts())
              .append("\n");

        report.append("======================================");

        return report.toString();
    }
}
