
package com.smartcart;

public class ProductIdGenerator {

    private int nextId;

    // Default constructor
    public ProductIdGenerator() {
        this(109);
    }

    // Parameterized constructor
    public ProductIdGenerator(int startingId) {

        if (startingId <= 0) {
            throw new IllegalArgumentException(
                    "Starting ID must be greater than zero."
            );
        }

        nextId = startingId;
    }

    // Generate next product ID
    public String generateProductId() {

        String productId = "P" + nextId;

        nextId++;

        return productId;
    }

    // Get current next ID
    public int getNextId() {
        return nextId;
    }

    // Reset ID generator
    public void resetGenerator() {
        nextId = 109;
    }

    // Reset to a custom starting ID
    public void resetGenerator(int startingId) {

        if (startingId > 0) {
            nextId = startingId;
        }
    }
}
