
package com.smartcart;

import java.util.Locale;

public class ProductStatistics {

    private ProductManager productManager;

    public ProductStatistics(ProductManager productManager) {

        if (productManager == null) {
            throw new IllegalArgumentException(
                "ProductManager cannot be null."
            );
        }

        this.productManager = productManager;
    }

    // Get average product price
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

    // Get highest priced product
    public Product getHighestPricedProduct() {

        Product[] products = productManager.getAllProducts();

        if (products == null || products.length == 0) {
            return null;
        }

        Product highest = null;

        for (Product product : products) {

            if (product != null &&
                    (highest == null ||
                    product.getPrice() > highest.getPrice())) {

                highest = product;
            }
        }

        return highest;
    }

    // Get lowest priced product
    public Product getLowestPricedProduct() {

        Product[] products = productManager.getAllProducts();

        if (products == null || products.length == 0) {
            return null;
        }

        Product lowest = null;

        for (Product product : products) {

            if (product != null &&
                    (lowest == null ||
                    product.getPrice() < lowest.getPrice())) {

                lowest = product;
            }
        }

        return lowest;
    }

    // Calculate total inventory value
    public double getInventoryValue() {

        Product[] products = productManager.getAllProducts();

        if (products == null) {
            return 0;
        }

        double total = 0;

        for (Product product : products) {

            if (product != null) {
                total += product.getPrice() * product.getStock();
            }
        }

        return total;
    }

    // Generate statistics report
    public String generateReport() {

        Product highest = getHighestPricedProduct();
        Product lowest = getLowestPricedProduct();

        if (highest == null || lowest == null) {
            return "No products available.";
        }

        StringBuilder report = new StringBuilder();

        report.append("====== PRODUCT STATISTICS ======\n");

        report.append("Total Products: ")
                .append(productManager.getTotalProducts())
                .append("\n");

        report.append("Average Price: Rs. ")
                .append(String.format(
                    Locale.US, "%.2f", getAveragePrice()
                ))
                .append("\n");

        report.append("Highest Price: ")
                .append(highest.getName())
                .append(" (Rs. ")
                .append(String.format(
                    Locale.US, "%.2f", highest.getPrice()
                ))
                .append(")\n");

        report.append("Lowest Price: ")
                .append(lowest.getName())
                .append(" (Rs. ")
                .append(String.format(
                    Locale.US, "%.2f", lowest.getPrice()
                ))
                .append(")\n");

        report.append("Inventory Value: Rs. ")
                .append(String.format(
                    Locale.US, "%.2f", getInventoryValue()
                ))
                .append("\n");

        report.append("================================");

        return report.toString();
    }
}
