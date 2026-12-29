
package com.smartcart;

public class NotificationManager {

    // Product added notification
    public String productAdded(String productName) {

        return productName + " added to your shopping cart successfully!";
    }

    // Product removed notification
    public String productRemoved(String productName) {

        return productName + " removed from your shopping cart.";
    }

    // Order placed notification
    public String orderPlaced(String orderId) {

        return "Your order " + orderId + " has been placed successfully!";
    }

    // Order completed notification
    public String orderCompleted(String orderId) {

        return "Your order " + orderId + " has been completed!";
    }

    // Out of stock notification
    public String outOfStock(String productName) {

        return productName + " is currently out of stock.";
    }

    // Insufficient stock notification
    public String insufficientStock(String productName) {

        return "Not enough stock available for " + productName + ".";
    }

    // Wishlist notification
    public String wishlistUpdated(String productName) {

        return productName + " added to your wishlist!";
    }

    // Empty cart notification
    public String emptyCart() {

        return "Your shopping cart is empty!";
    }

    // General success notification
    public String success(String message) {

        return "SUCCESS: " + message;
    }

    // General error notification
    public String error(String message) {

        return "ERROR: " + message;
    }
}
