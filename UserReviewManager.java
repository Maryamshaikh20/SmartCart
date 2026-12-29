package com.smartcart;

public class UserReviewManager {

    private final ReviewManager reviewManager;
    private final ProductManager productManager;

    public UserReviewManager(ReviewManager reviewManager, ProductManager productManager) {
        if (reviewManager == null || productManager == null) {
            throw new IllegalArgumentException("Manager objects cannot be null.");
        }
        this.reviewManager = reviewManager;
        this.productManager = productManager;
    }

    public boolean addReview(String productId, String customerName, int rating, String comment) {
        if (productId == null || productId.isBlank() || customerName == null || customerName.isBlank()
                || comment == null || comment.isBlank() || rating < 1 || rating > 5
                || productManager.searchProduct(productId.trim()) == null) {
            return false;
        }
        return reviewManager.addReview(new ProductReview(
                productId.trim(), customerName.trim(), rating, comment.trim()));
    }

    public ProductReview[] getProductReviews(String productId) {
        if (productId == null || productId.isBlank()) {
            return new ProductReview[0];
        }
        return reviewManager.getReviewsForProduct(productId.trim());
    }

    public double getAverageRating(String productId) {
        return productId == null || productId.isBlank() ? 0
                : reviewManager.getAverageRating(productId.trim());
    }

    public int getReviewCount(String productId) {
        return productId == null || productId.isBlank() ? 0
                : reviewManager.getReviewCount(productId.trim());
    }
}
