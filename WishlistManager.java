
package com.smartcart;

public class WishlistManager {

    private Wishlist wishlist;
    private ProductManager productManager;
    private ActivityLogger activityLogger;

    public WishlistManager(
            Wishlist wishlist,
            ProductManager productManager,
            ActivityLogger activityLogger) {

        if (wishlist == null || productManager == null || activityLogger == null) {
            throw new IllegalArgumentException("Wishlist components cannot be null.");
        }

        this.wishlist = wishlist;
        this.productManager = productManager;
        this.activityLogger = activityLogger;
    }

    // Add product to wishlist
    public String addToWishlist(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return "Please enter a valid product ID.";
        }

        productId = productId.trim();

        Product product = productManager.searchProduct(productId);

        if (product == null) {
            return "Product not found.";
        }

        if (wishlist.containsProduct(productId)) {
            return "Product is already in your wishlist.";
        }

        if (wishlist.addProduct(product)) {

            activityLogger.logActivity(
                    product.getName() + " added to wishlist."
            );

            return "Product added to wishlist successfully.";
        }

        return "Wishlist is full.";
    }

    // Remove product from wishlist
    public String removeFromWishlist(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return "Please enter a valid product ID.";
        }

        productId = productId.trim();

        if (wishlist.removeProduct(productId)) {

            activityLogger.logActivity(
                    "Product " + productId + " removed from wishlist."
            );

            return "Product removed from wishlist.";
        }

        return "Product not found in wishlist.";
    }

    // Get all wishlist products
    public Product[] getWishlistProducts() {
        return wishlist.getAllProducts();
    }

    // Get wishlist count
    public int getWishlistCount() {
        return wishlist.getSize();
    }

    // Check wishlist
    public boolean isWishlistEmpty() {
        return wishlist.isEmpty();
    }

    // Clear wishlist
    public void clearWishlist() {

        if (wishlist.isEmpty()) {
            return;
        }

        wishlist.clearWishlist();
        activityLogger.logActivity("Wishlist cleared.");
    }
}
