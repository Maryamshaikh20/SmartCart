
package com.smartcart;

public class UserCartManager {

    private ShoppingCart shoppingCart;
    private ProductManager productManager;
    private InventoryManager inventoryManager;

    public UserCartManager(
            ShoppingCart shoppingCart,
            ProductManager productManager,
            InventoryManager inventoryManager) {

        if (shoppingCart == null
                || productManager == null
                || inventoryManager == null) {

            throw new IllegalArgumentException(
                "Manager objects cannot be null."
            );
        }

        this.shoppingCart = shoppingCart;
        this.productManager = productManager;
        this.inventoryManager = inventoryManager;
    }

    // Add product to cart
    public boolean addToCart(String productId, int quantity) {

        if (productId == null
                || productId.trim().isEmpty()
                || quantity <= 0) {
            return false;
        }

        Product product = productManager.searchProduct(
            productId.trim()
        );

        if (product == null) {
            return false;
        }

        int alreadyInCart = shoppingCart.getQuantity(productId.trim());

        if (product.getStock() < alreadyInCart + quantity) {
            return false;
        }

        for (int i = 0; i < quantity; i++) {
            shoppingCart.addProduct(product);
        }

        return shoppingCart.getQuantity(productId.trim()) == alreadyInCart + quantity;
    }

    // Remove product from cart
    public boolean removeFromCart(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return false;
        }

        int previousCount = shoppingCart.getItemCount();

        shoppingCart.removeProduct(productId.trim());

        return shoppingCart.getItemCount() < previousCount;
    }

    // Increase quantity
    public boolean increaseQuantity(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return false;
        }

        Product product = productManager.searchProduct(
            productId.trim()
        );

        if (product == null) {
            return false;
        }

        int currentQuantity = shoppingCart.getQuantity(productId.trim());

        if (currentQuantity >= product.getStock()) {
            return false;
        }

        shoppingCart.increaseQuantity(productId.trim());

        return true;
    }

    // Decrease quantity
    public boolean decreaseQuantity(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return false;
        }

        int currentQuantity = shoppingCart.getQuantity(productId.trim());

        if (currentQuantity <= 0) {
            return false;
        }

        shoppingCart.decreaseQuantity(productId.trim());

        return true;
    }

    // Get cart products
    public Product[] getCartProducts() {
        return shoppingCart.getProducts();
    }

    // Get quantity of a product
    public int getQuantity(String productId) {
        return shoppingCart.getQuantity(productId);
    }

    // Get cart total
    public double getCartTotal() {
        return shoppingCart.getTotal();
    }

    // Get cart item count
    public int getCartItemCount() {
        return shoppingCart.getItemCount();
    }

    // Check empty cart
    public boolean isCartEmpty() {
        return shoppingCart.isEmpty();
    }

    // Clear cart
    public void clearCart() {
        shoppingCart.clearCart();
    }
}
