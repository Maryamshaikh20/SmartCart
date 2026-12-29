
package com.smartcart;

public class StockReport {

    private ProductManager productManager;
    private InventoryManager inventoryManager;
    private LowStockAlert lowStockAlert;
    private ProductFilter productFilter;

    public StockReport(ProductManager productManager,
                       InventoryManager inventoryManager,
                       LowStockAlert lowStockAlert) {

        if (productManager == null ||
            inventoryManager == null ||
            lowStockAlert == null) {

            throw new IllegalArgumentException(
                "Managers cannot be null."
            );
        }

        this.productManager = productManager;
        this.inventoryManager = inventoryManager;
        this.lowStockAlert = lowStockAlert;
        this.productFilter = new ProductFilter();
    }

    // Get total products
    public int getTotalProducts() {
        return productManager.getTotalProducts();
    }

    // Get total stock
    public int getTotalStock() {
        return inventoryManager.getTotalStock();
    }

    // Get products with low stock
    public Product[] getLowStockProducts() {
        return lowStockAlert.getLowStockProducts(
            productManager.getAllProducts()
        );
    }

    // Get low stock count
    public int getLowStockCount() {
        return lowStockAlert.getLowStockCount(
            productManager.getAllProducts()
        );
    }

    // Get available products
    public Product[] getAvailableProducts() {
        return productFilter.filterAvailableProducts(
            productManager.getAllProducts()
        );
    }

    // Generate complete stock report
    public String generateStockReport() {

        StringBuilder report = new StringBuilder();

        report.append("========== STOCK REPORT ==========\n");

        report.append("Total Products: ")
                .append(getTotalProducts())
                .append("\n");

        report.append("Total Stock Units: ")
                .append(getTotalStock())
                .append("\n");

        report.append("Low Stock Products: ")
                .append(getLowStockCount())
                .append("\n");

        report.append("----------------------------------\n");

        Product[] lowStockProducts = getLowStockProducts();

        if (lowStockProducts.length == 0) {

            report.append("No low stock products.\n");

        } else {

            for (Product product : lowStockProducts) {

                report.append(product.getName())
                        .append(" - Stock: ")
                        .append(product.getStock())
                        .append("\n");
            }
        }

        report.append("==================================");

        return report.toString();
    }
}
