
package com.smartcart;

import java.util.Locale;

public class CartItem {

    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {

        if (product == null) {
            throw new IllegalArgumentException(
                "Product cannot be null."
            );
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be greater than zero."
            );
        }

        if (quantity > product.getStock()) {
            throw new IllegalArgumentException(
                "Quantity cannot exceed available stock."
            );
        }

        this.product = product;
        this.quantity = quantity;
    }

    // Get product
    public Product getProduct() {
        return product;
    }

    // Update product
    public void setProduct(Product product) {

        if (product == null) {
            return;
        }

        if (quantity > product.getStock()) {
            return;
        }

        this.product = product;
    }

    // Get quantity
    public int getQuantity() {
        return quantity;
    }

    // Set quantity
    public void setQuantity(int quantity) {

        if (quantity > 0 && quantity <= product.getStock()) {
            this.quantity = quantity;
        }
    }

    // Increase quantity
    public void increaseQuantity() {

        if (quantity < product.getStock()) {
            quantity++;
        }
    }

    // Decrease quantity
    public void decreaseQuantity() {

        if (quantity > 1) {
            quantity--;
        }
    }

    // Calculate item subtotal
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    // Get item details
    public String getItemDetails() {

        return product.getName()
                + " x " + quantity
                + " = Rs. "
                + String.format(Locale.US, "%.2f", getSubtotal());
    }
}
