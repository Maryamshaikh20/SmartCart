
package com.smartcart;

import java.time.LocalDateTime;

public class ProductReview {

    private String productId;
    private String customerName;
    private int rating;
    private String comment;
    private LocalDateTime reviewDate;

    // Constructor
    public ProductReview(
            String productId,
            String customerName,
            int rating,
            String comment) {

        this.productId = productId;
        this.customerName = customerName;
        this.rating = rating;
        this.comment = comment;
        this.reviewDate = LocalDateTime.now();
    }

    // Get product ID
    public String getProductId() {
        return productId;
    }

    // Get customer name
    public String getCustomerName() {
        return customerName;
    }

    // Get rating
    public int getRating() {
        return rating;
    }

    // Get comment
    public String getComment() {
        return comment;
    }

    // Get review date
    public LocalDateTime getReviewDate() {
        return reviewDate;
    }

    // Update rating
    public void setRating(int rating) {

        if (rating >= 1 && rating <= 5) {
            this.rating = rating;
        }
    }

    // Update comment
    public void setComment(String comment) {

        if (comment != null && !comment.trim().isEmpty()) {
            this.comment = comment;
        }
    }

    // Display review
    public String getReviewDetails() {

        return "Product ID: " + productId
                + "\nCustomer: " + customerName
                + "\nRating: " + rating + "/5"
                + "\nComment: " + comment
                + "\nDate: " + reviewDate;
    }
}
