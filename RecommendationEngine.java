
package com.smartcart;

public class RecommendationEngine {

    private ProductGraph productGraph;
    private PurchaseHistory purchaseHistory;

    public RecommendationEngine(ProductGraph productGraph,
                                PurchaseHistory purchaseHistory) {

        this.productGraph = productGraph;
        this.purchaseHistory = purchaseHistory;
    }

    // Get recommendations based on selected product
    public Product[] getRecommendations(String productId) {

        if (productGraph == null
                || productId == null
                || productId.trim().isEmpty()) {

            return new Product[0];
        }

        Product[] recommendations =
                productGraph.getRecommendations(productId.trim());

        if (recommendations == null || recommendations.length == 0) {
            return new Product[0];
        }

        // Sort recommendations by purchase frequency
        if (purchaseHistory != null) {

            for (int i = 0; i < recommendations.length - 1; i++) {

                int maxIndex = i;

                for (int j = i + 1; j < recommendations.length; j++) {

                    if (recommendations[j] == null) {
                        continue;
                    }

                    if (recommendations[maxIndex] == null) {
                        maxIndex = j;
                        continue;
                    }

                    int currentCount =
                            purchaseHistory.getPurchaseCount(
                                    recommendations[j].getId());

                    int maxCount =
                            purchaseHistory.getPurchaseCount(
                                    recommendations[maxIndex].getId());

                    if (currentCount > maxCount) {
                        maxIndex = j;
                    }
                }

                Product temp = recommendations[i];
                recommendations[i] = recommendations[maxIndex];
                recommendations[maxIndex] = temp;
            }
        }

        return recommendations;
    }

    // Get personalized recommendations
    public Product[] getPersonalizedRecommendations() {

        if (purchaseHistory == null) {
            return new Product[0];
        }

        Product[] products =
                purchaseHistory.getMostPurchasedProducts();

        return products == null ? new Product[0] : products;
    }

    // Update purchase history
    public void updatePurchaseHistory(Product product, int quantity) {

        if (purchaseHistory != null
                && product != null
                && quantity > 0) {

            purchaseHistory.recordPurchase(product, quantity);
        }
    }
}
