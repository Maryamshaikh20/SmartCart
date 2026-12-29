
package com.smartcart;

public class AdminInventoryManager {

    private ProductManager productManager;
    private InventoryManager inventoryManager;

    public AdminInventoryManager(
            ProductManager productManager,
            InventoryManager inventoryManager) {

        if (productManager == null || inventoryManager == null) {
            throw new IllegalArgumentException(
                "Managers cannot be null."
            );
        }

        this.productManager = productManager;
        this.inventoryManager = inventoryManager;
    }

    // Get all inventory products
    public Product[] getAllProducts() {
        return productManager.getAllProducts();
    }

    // Search product
    public Product searchProduct(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return null;
        }

        return productManager.searchProduct(productId.trim());
    }

    // Get stock of a product
    public int getProductStock(String productId) {

        Product product = searchProduct(productId);

        if (product == null) {
            return -1;
        }

        return product.getStock();
    }

    // Update product stock
    public boolean updateStock(String productId, int newStock) {

        if (newStock < 0) {
            return false;
        }

        Product product = searchProduct(productId);

        if (product == null) {
            return false;
        }

        product.setStock(newStock);

        return true;
    }

    // Check product availability
    public boolean isProductAvailable(String productId) {

        Product product = searchProduct(productId);

        return product != null && product.getStock() > 0;
    }

    // Get low stock products
    public Product[] getLowStockProducts(int threshold) {

        if (threshold < 0) {
            return new Product[0];
        }

        Product[] allProducts = getAllProducts();

        int count = 0;

        for (Product product : allProducts) {
            if (product != null && product.getStock() <= threshold) {
                count++;
            }
        }

        Product[] lowStockProducts = new Product[count];
        int index = 0;

        for (Product product : allProducts) {
            if (product != null && product.getStock() <= threshold) {
                lowStockProducts[index++] = product;
            }
        }

        return lowStockProducts;
    }

    // Total available stock
    public int getTotalStock() {
        return inventoryManager.getTotalStock();
    }

    // Get available stock
    public int getAvailableStock() {
        return inventoryManager.getTotalStock();
    }

    // Total products
    public int getTotalProducts() {
        return productManager.getTotalProducts();
    }

    // Generate inventory report
    public String generateInventoryReport() {

        Product[] products = getAllProducts();

        StringBuilder report = new StringBuilder();

        report.append("========== INVENTORY REPORT ==========\n");
        report.append("Total Products: ")
              .append(getTotalProducts())
              .append("\n");

        report.append("Total Stock: ")
              .append(getTotalStock())
              .append("\n");

        report.append("Available Stock: ")
              .append(getAvailableStock())
              .append("\n\n");

        for (Product product : products) {

            if (product != null) {
                report.append(product.getId())
                      .append(" | ")
                      .append(product.getName())
                      .append(" | Stock: ")
                      .append(product.getStock())
                      .append("\n");
            }
        }

        return report.toString();
    }
}
