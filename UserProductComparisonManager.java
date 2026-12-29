
package com.smartcart;

public class UserProductComparisonManager {

    private ProductManager productManager;

    public UserProductComparisonManager(ProductManager productManager) {

        if (productManager == null) {
            throw new IllegalArgumentException(
                "ProductManager cannot be null."
            );
        }

        this.productManager = productManager;
    }

    // Compare two products
    public Product[] compareProducts(String firstId, String secondId) {

        if (firstId == null || secondId == null ||
            firstId.trim().isEmpty() || secondId.trim().isEmpty() ||
            firstId.equalsIgnoreCase(secondId)) {

            return new Product[0];
        }

        Product first = productManager.searchProduct(firstId.trim());
        Product second = productManager.searchProduct(secondId.trim());

        if (first == null || second == null) {
            return new Product[0];
        }

        return new Product[]{first, second};
    }

    // Find cheapest product from comparison
    public Product getCheapestProduct(Product[] products) {

        if (products == null || products.length == 0) {
            return null;
        }

        Product cheapest = null;

        for (Product product : products) {

            if (product != null &&
                (cheapest == null ||
                 product.getPrice() < cheapest.getPrice())) {

                cheapest = product;
            }
        }

        return cheapest;
    }

    // Find product with highest stock
    public Product getHighestStockProduct(Product[] products) {

        if (products == null || products.length == 0) {
            return null;
        }

        Product highest = null;

        for (Product product : products) {

            if (product != null &&
                (highest == null ||
                 product.getStock() > highest.getStock())) {

                highest = product;
            }
        }

        return highest;
    }

    // Generate comparison report
    public String generateComparisonReport(
            String firstId, String secondId) {

        Product[] products = compareProducts(firstId, secondId);

        if (products.length == 0) {
            return "Products not found or invalid comparison.";
        }

        StringBuilder report = new StringBuilder();

        report.append("========== PRODUCT COMPARISON ==========\n");

        for (Product product : products) {

            report.append("Product: ")
                  .append(product.getName())
                  .append("\n");

            report.append("ID: ")
                  .append(product.getId())
                  .append("\n");

            report.append("Category: ")
                  .append(product.getCategory())
                  .append("\n");

            report.append("Price: Rs. ")
                  .append(product.getPrice())
                  .append("\n");

            report.append("Available Stock: ")
                  .append(product.getStock())
                  .append("\n");

            report.append("----------------------------------------\n");
        }

        Product cheapest = getCheapestProduct(products);

        report.append("Cheapest Option: ")
              .append(cheapest.getName())
              .append("\n");

        report.append("========================================");

        return report.toString();
    }
}
