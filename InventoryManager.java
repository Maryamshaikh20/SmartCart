
package com.smartcart;

public class InventoryManager {

    private ProductManager productManager;

    // Constructor
    public InventoryManager(ProductManager productManager) {

        if (productManager == null) {
            throw new IllegalArgumentException(
                    "ProductManager cannot be null."
            );
        }

        this.productManager = productManager;
    }

    // Check product availability
    public boolean isProductAvailable(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return false;
        }

        Product product = productManager.searchProduct(productId);

        return product != null && product.getStock() > 0;
    }

    // Check requested quantity
    public boolean hasEnoughStock(String productId, int quantity) {

        if (productId == null || productId.trim().isEmpty()
                || quantity <= 0) {
            return false;
        }

        Product product = productManager.searchProduct(productId);

        return product != null && product.getStock() >= quantity;
    }

    // Reduce stock
    public boolean reduceStock(String productId, int quantity) {

        if (!hasEnoughStock(productId, quantity)) {
            return false;
        }

        Product product = productManager.searchProduct(productId);

        product.setStock(product.getStock() - quantity);

        return true;
    }

    // Increase stock
    public boolean increaseStock(String productId, int quantity) {

        if (productId == null || productId.trim().isEmpty()
                || quantity <= 0) {
            return false;
        }

        Product product = productManager.searchProduct(productId);

        if (product == null) {
            return false;
        }

        product.setStock(product.getStock() + quantity);

        return true;
    }

    // Get available stock
    public int getAvailableStock(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return 0;
        }

        Product product = productManager.searchProduct(productId);

        return product == null ? 0 : product.getStock();
    }

    // Get total stock
    public int getTotalStock() {

        Product[] products = productManager.getAllProducts();

        int totalStock = 0;

        for (Product product : products) {

            if (product != null) {
                totalStock += product.getStock();
            }
        }

        return totalStock;
    }
}
