
package com.smartcart;

public class LowStockAlert {

    private int stockLimit;

    public LowStockAlert() {
        stockLimit = 5;
    }

    public LowStockAlert(int stockLimit) {

        if (stockLimit >= 0) {
            this.stockLimit = stockLimit;
        } else {
            this.stockLimit = 5;
        }
    }

    // Check whether a product has low stock
    public boolean isLowStock(Product product) {

        if (product == null) {
            return false;
        }

        return product.getStock() <= stockLimit;
    }

    // Get all products with low stock
    public Product[] getLowStockProducts(Product[] products) {

        if (products == null) {
            return new Product[0];
        }

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (isLowStock(products[i])) {
                count++;
            }
        }

        Product[] lowStockProducts = new Product[count];
        int index = 0;

        for (int i = 0; i < products.length; i++) {

            if (isLowStock(products[i])) {
                lowStockProducts[index] = products[i];
                index++;
            }
        }

        return lowStockProducts;
    }

    // Count low-stock products
    public int getLowStockCount(Product[] products) {

        if (products == null) {
            return 0;
        }

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (isLowStock(products[i])) {
                count++;
            }
        }

        return count;
    }

    // Update stock alert limit
    public void setStockLimit(int stockLimit) {

        if (stockLimit >= 0) {
            this.stockLimit = stockLimit;
        }
    }

    // Get current stock alert limit
    public int getStockLimit() {
        return stockLimit;
    }

    // Generate low-stock report
    public String generateAlert(Product[] products) {

        Product[] lowStock = getLowStockProducts(products);

        if (lowStock.length == 0) {
            return "All products have sufficient stock.";
        }

        StringBuilder alert = new StringBuilder();

        alert.append("LOW STOCK ALERT\n");
        alert.append("-------------------------\n");

        for (int i = 0; i < lowStock.length; i++) {

            alert.append(lowStock[i].getName())
                    .append(" - Remaining: ")
                    .append(lowStock[i].getStock())
                    .append("\n");
        }

        return alert.toString();
    }
}
