
package com.smartcart;

public class UserProductAvailabilityManager {

    private ProductManager productManager;
    private InventoryManager inventoryManager;

    public UserProductAvailabilityManager(
            ProductManager productManager,
            InventoryManager inventoryManager) {

        if (productManager == null || inventoryManager == null) {
            throw new IllegalArgumentException(
                "Manager objects cannot be null."
            );
        }

        this.productManager = productManager;
        this.inventoryManager = inventoryManager;
    }

    // Check product availability
    public boolean isAvailable(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return false;
        }

        Product product = productManager.searchProduct(
            productId.trim()
        );

        return product != null &&
               inventoryManager.isProductAvailable(productId.trim());
    }

    // Get available stock
    public int getAvailableStock(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return 0;
        }

        Product product = productManager.searchProduct(
            productId.trim()
        );

        if (product == null) {
            return 0;
        }

        return inventoryManager.getAvailableStock(productId.trim());
    }

    // Get product availability message
    public String getAvailabilityMessage(String productId) {

        Product product = productManager.searchProduct(productId);

        if (product == null) {
            return "Product not found.";
        }

        int stock = getAvailableStock(productId);

        if (stock <= 0) {
            return product.getName() + " is currently out of stock.";
        }

        return product.getName() + " is available. Stock: " + stock;
    }

    // Check requested quantity
    public boolean hasEnoughStock(String productId, int quantity) {

        if (quantity <= 0 || productId == null
                || productId.trim().isEmpty()) {
            return false;
        }

        return inventoryManager.hasEnoughStock(
            productId.trim(),
            quantity
        );
    }
}
