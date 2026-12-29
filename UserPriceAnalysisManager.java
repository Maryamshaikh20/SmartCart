
package com.smartcart;

public class UserPriceAnalysisManager {

    private ProductManager productManager;

    public UserPriceAnalysisManager(ProductManager productManager) {

        if (productManager == null) {
            throw new IllegalArgumentException(
                "ProductManager cannot be null."
            );
        }

        this.productManager = productManager;
    }

    // Find cheapest product
    public Product getCheapestProduct() {

        Product[] products = productManager.getAllProducts();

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

    // Find most expensive product
    public Product getMostExpensiveProduct() {

        Product[] products = productManager.getAllProducts();

        if (products == null || products.length == 0) {
            return null;
        }

        Product expensive = null;

        for (Product product : products) {

            if (product != null &&
                (expensive == null ||
                 product.getPrice() > expensive.getPrice())) {

                expensive = product;
            }
        }

        return expensive;
    }

    // Calculate average product price
    public double getAveragePrice() {

        Product[] products = productManager.getAllProducts();

        if (products == null || products.length == 0) {
            return 0;
        }

        double total = 0;
        int count = 0;

        for (Product product : products) {

            if (product != null) {
                total += product.getPrice();
                count++;
            }
        }

        return count == 0 ? 0 : total / count;
    }

    // Generate price analysis report
    public String generatePriceReport() {

        Product cheapest = getCheapestProduct();
        Product expensive = getMostExpensiveProduct();

        StringBuilder report = new StringBuilder();

        report.append("========== PRICE ANALYSIS ==========\n");

        if (cheapest == null || expensive == null) {
            report.append("No products available.\n");
            return report.toString();
        }

        report.append("Cheapest Product: ")
              .append(cheapest.getName())
              .append(" - Rs. ")
              .append(cheapest.getPrice())
              .append("\n");

        report.append("Most Expensive Product: ")
              .append(expensive.getName())
              .append(" - Rs. ")
              .append(expensive.getPrice())
              .append("\n");

        report.append("Average Product Price: Rs. ")
              .append(String.format("%.2f", getAveragePrice()))
              .append("\n");

        report.append("====================================");

        return report.toString();
    }
}
