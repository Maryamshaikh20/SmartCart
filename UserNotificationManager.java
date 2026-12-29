package com.smartcart;

public class UserNotificationManager {

    private final NotificationManager notificationManager;

    public UserNotificationManager(NotificationManager notificationManager) {
        if (notificationManager == null) {
            throw new IllegalArgumentException("NotificationManager cannot be null.");
        }
        this.notificationManager = notificationManager;
    }

    public String notifyOrderPlaced(String orderId) {
        return orderId == null || orderId.isBlank() ? notificationManager.error("Invalid order ID.")
                : notificationManager.orderPlaced(orderId.trim());
    }

    public String notifyPaymentSuccess() {
        return notificationManager.success("Your payment was successful.");
    }

    public String notifyOutOfStock(String productName) {
        return productName == null || productName.isBlank() ? notificationManager.error("Invalid product name.")
                : notificationManager.outOfStock(productName.trim());
    }

    public String sendNotification(String message) {
        return message == null || message.isBlank() ? notificationManager.error("Notification cannot be empty.")
                : notificationManager.success(message.trim());
    }
}
