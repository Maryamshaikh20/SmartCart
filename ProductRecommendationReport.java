
package com.smartcart;

import java.util.Locale;

public class ProductRecommendationReport {

    private RecommendationEngine recommendationEngine;
    private ProductManager productManager;

    public ProductRecommendationReport(
            RecommendationEngine recommendationEngine,
            ProductManager productManager) {

        if (recommendationEngine == null || productManager == null) {
            throw new IllegalArgumentException(
                "RecommendationEngine and ProductManager cannot be null."
            );
        }

        this.recommendationEngine = recommendationEngine;
        this.productManager = productManager;
    }

    // Get recommendations for a product
    public Product[] getRecommendations(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return new Product[0];
        }

        Product[] recommendations =
                recommendationEngine.getRecommendations(productId);

        return recommendations == null
                ? new Product[0]
                : recommendations;
    }

    // Generate recommendation report
    public String generateReport(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return "Please provide a valid product ID.";
        }

        Product selectedProduct =
                productManager.searchProduct(productId.trim());

        if (selectedProduct == null) {
            return "Product not found.";
        }

        Product[] recommendations = getRecommendations(productId);

        StringBuilder report = new StringBuilder();

        report.append("====== RECOMMENDATION REPORT ======\n");

        report.append("Selected Product: ")
                .append(selectedProduct.getName())
                .append("\n\n");

        if (recommendations.length == 0) {

            report.append("No recommendations available.");

        } else {

            report.append("Recommended Products:\n");

            for (int i = 0; i < recommendations.length; i++) {

                Product product = recommendations[i];

                if (product == null) {
                    continue;
                }

                report.append(i + 1)
                        .append(". ")
                        .append(product.getName())
                        .append(" - Rs. ")
                        .append(String.format(
                            Locale.US,
                            "%.2f",
                            product.getPrice()
                        ))
                        .append("\n");
            }
        }

        report.append("===================================");

        return report.toString();
    }
}
