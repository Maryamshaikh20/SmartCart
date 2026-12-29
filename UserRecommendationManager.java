
package com.smartcart;

public class UserRecommendationManager {

    private RecommendationEngine recommendationEngine;
    private ProductManager productManager;
    private PurchaseHistory purchaseHistory;

    public UserRecommendationManager(
            RecommendationEngine recommendationEngine,
            ProductManager productManager,
            PurchaseHistory purchaseHistory) {

        if (recommendationEngine == null
                || productManager == null
                || purchaseHistory == null) {

            throw new IllegalArgumentException(
                "Recommendation objects cannot be null."
            );
        }

        this.recommendationEngine = recommendationEngine;
        this.productManager = productManager;
        this.purchaseHistory = purchaseHistory;
    }

    // Get recommendations for a selected product
    public Product[] getRecommendations(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return new Product[0];
        }

        Product product = productManager.searchProduct(
            productId.trim()
        );

        if (product == null) {
            return new Product[0];
        }

        return recommendationEngine.getRecommendations(
            productId.trim()
        );
    }

    // Get personalized recommendations
    public Product[] getPersonalizedRecommendations() {

        return recommendationEngine.getPersonalizedRecommendations();
    }

    // Record a product purchase
    public void recordPurchase(Product product, int quantity) {

        if (product == null || quantity <= 0) {
            return;
        }

        purchaseHistory.recordPurchase(product, quantity);

        recommendationEngine.updatePurchaseHistory(
            product, quantity
        );
    }

    // Get most purchased products
    public Product[] getFrequentlyPurchasedProducts() {

        return purchaseHistory.getMostPurchasedProducts();
    }

    // Get purchase count for a product
    public int getPurchaseCount(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return 0;
        }

        Product product = productManager.searchProduct(
            productId.trim()
        );

        if (product == null) {
            return 0;
        }

        return purchaseHistory.getPurchaseCount(productId.trim());
    }

    // Get total products in purchase history
    public int getPurchaseHistorySize() {
        return purchaseHistory.getSize();
    }

    // Check purchase history
    public boolean hasPurchaseHistory() {
        return !purchaseHistory.isEmpty();
    }
}
