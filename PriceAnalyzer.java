
package com.smartcart;

public class PriceAnalyzer {

    // Find the most expensive product
    public Product getMostExpensiveProduct(Product[] products) {

        if (products == null || products.length == 0) {
            return null;
        }

        Product expensive = products[0];

        for (int i = 1; i < products.length; i++) {

            if (products[i].getPrice() > expensive.getPrice()) {
                expensive = products[i];
            }
        }

        return expensive;
    }

    // Find the cheapest product
    public Product getCheapestProduct(Product[] products) {

        if (products == null || products.length == 0) {
            return null;
        }

        Product cheapest = products[0];

        for (int i = 1; i < products.length; i++) {

            if (products[i].getPrice() < cheapest.getPrice()) {
                cheapest = products[i];
            }
        }

        return cheapest;
    }

    // Calculate average product price
    public double getAveragePrice(Product[] products) {

        if (products == null || products.length == 0) {
            return 0;
        }

        double total = 0;

        for (int i = 0; i < products.length; i++) {
            total += products[i].getPrice();
        }

        return total / products.length;
    }

    // Calculate total value of all available stock
    public double getTotalInventoryValue(Product[] products) {

        if (products == null) {
            return 0;
        }

        double total = 0;

        for (int i = 0; i < products.length; i++) {

            total += products[i].getPrice() * products[i].getStock();
        }

        return total;
    }

    // Get products within a specific price range
    public int countProductsInPriceRange(
            Product[] products,
            double minimum,
            double maximum) {

        if (products == null || minimum < 0 || maximum < minimum) {
            return 0;
        }

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getPrice() >= minimum
                    && products[i].getPrice() <= maximum) {

                count++;
            }
        }

        return count;
    }
}
