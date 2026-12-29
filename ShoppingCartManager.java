
package com.smartcart;

public class ShoppingCartManager {

    private ShoppingCart cart;
    private ProductManager productManager;
    private ActivityLogger activityLogger;

    public ShoppingCartManager(
            ShoppingCart cart,
            ProductManager productManager,
            ActivityLogger activityLogger) {

        if (cart == null || productManager == null ||
                activityLogger == null) {
            throw new IllegalArgumentException(
                "Cart, ProductManager and ActivityLogger cannot be null."
            );
        }

        this.cart = cart;
        this.productManager = productManager;
        this.activityLogger = activityLogger;
    }

    // Add product to cart
    public String addToCart(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return "Please enter a valid product ID.";
        }

        productId = productId.trim();

        Product product = productManager.searchProduct(productId);

        if (product == null) {
            return "Product not found.";
        }

        int previousQuantity = cart.getQuantity(productId);

        cart.addProduct(product);

        int newQuantity = cart.getQuantity(productId);

        if (newQuantity == previousQuantity) {
            return "Product could not be added. Stock may be unavailable.";
        }

        activityLogger.logActivity(
            product.getName() + " added to shopping cart."
        );

        return product.getName() + " added to cart successfully.";
    }

    // Remove product from cart
    public String removeFromCart(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return "Invalid product ID.";
        }

        productId = productId.trim();

        if (cart.getQuantity(productId) == 0) {
            return "Product is not in the cart.";
        }

        cart.removeProduct(productId);

        activityLogger.logActivity(
            "Product " + productId + " removed from shopping cart."
        );

        return "Product removed from cart.";
    }

    // Increase product quantity
    public String increaseQuantity(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return "Invalid product ID.";
        }

        productId = productId.trim();

        int previousQuantity = cart.getQuantity(productId);

        if (previousQuantity == 0) {
            return "Product is not in the cart.";
        }

        cart.increaseQuantity(productId);

        if (cart.getQuantity(productId) == previousQuantity) {
            return "Cannot increase quantity. Maximum stock reached.";
        }

        activityLogger.logActivity(
            "Quantity increased for product " + productId + "."
        );

        return "Quantity increased successfully.";
    }

    // Decrease product quantity
    public String decreaseQuantity(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return "Invalid product ID.";
        }

        productId = productId.trim();

        int previousQuantity = cart.getQuantity(productId);

        if (previousQuantity == 0) {
            return "Product is not in the cart.";
        }

        cart.decreaseQuantity(productId);

        activityLogger.logActivity(
            "Quantity decreased for product " + productId + "."
        );

        return "Quantity decreased successfully.";
    }

    // Get current cart
    public ShoppingCart getCart() {
        return cart;
    }

    // Get cart total
    public double getCartTotal() {
        return cart.getTotal();
    }

    // Clear cart
    public void clearCart() {

        if (cart.isEmpty()) {
            return;
        }

        cart.clearCart();

        activityLogger.logActivity(
            "Shopping cart cleared."
        );
    }
}
