package com.smartcart;

public class ReviewManager {

    private ProductReview[] reviews;
    private int reviewCount;
    private static final int CAPACITY = 200;

    public ReviewManager() {
        reviews = new ProductReview[CAPACITY];
        reviewCount = 0;
    }

    // Add a new review
    public boolean addReview(ProductReview review) {

        if (review == null || reviewCount >= CAPACITY) {
            return false;
        }

        reviews[reviewCount] = review;
        reviewCount++;

        return true;
    }

    // Get all reviews of a particular product
    public ProductReview[] getReviewsForProduct(String productId) {

        int count = 0;

        for (int i = 0; i < reviewCount; i++) {
            if (reviews[i].getProductId().equalsIgnoreCase(productId)) {
                count++;
            }
        }

        ProductReview[] result = new ProductReview[count];
        int index = 0;

        for (int i = 0; i < reviewCount; i++) {
            if (reviews[i].getProductId().equalsIgnoreCase(productId)) {
                result[index] = reviews[i];
                index++;
            }
        }

        return result;
    }

    // Calculate average rating
    public double getAverageRating(String productId) {

        int totalRating = 0;
        int count = 0;

        for (int i = 0; i < reviewCount; i++) {

            if (reviews[i].getProductId().equalsIgnoreCase(productId)) {
                totalRating += reviews[i].getRating();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return (double) totalRating / count;
    }

    // Count reviews of a product
    public int getReviewCount(String productId) {

        int count = 0;

        for (int i = 0; i < reviewCount; i++) {

            if (reviews[i].getProductId().equalsIgnoreCase(productId)) {
                count++;
            }
        }

        return count;
    }

    // Delete a review
    public boolean deleteReview(String productId, String customerName) {

        for (int i = 0; i < reviewCount; i++) {

            if (reviews[i].getProductId().equalsIgnoreCase(productId)
                    && reviews[i].getCustomerName().equalsIgnoreCase(customerName)) {

                for (int j = i; j < reviewCount - 1; j++) {
                    reviews[j] = reviews[j + 1];
                }

                reviews[reviewCount - 1] = null;
                reviewCount--;

                return true;
            }
        }

        return false;
    }

    // Get all reviews
    public ProductReview[] getAllReviews() {

        ProductReview[] result = new ProductReview[reviewCount];

        for (int i = 0; i < reviewCount; i++) {
            result[i] = reviews[i];
        }

        return result;
    }

    public int getTotalReviews() {
        return reviewCount;
    }

    public boolean isEmpty() {
        return reviewCount == 0;
    }

    public void clearReviews() {

        for (int i = 0; i < reviewCount; i++) {
            reviews[i] = null;
        }

        reviewCount = 0;
    }
}