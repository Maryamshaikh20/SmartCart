
package com.smartcart;

public class OrderTrackingManager {

    private DeliveryManager deliveryManager;
    private OrderHistory orderHistory;

    public OrderTrackingManager(
            DeliveryManager deliveryManager,
            OrderHistory orderHistory) {

        if (deliveryManager == null || orderHistory == null) {
            throw new IllegalArgumentException(
                "DeliveryManager and OrderHistory cannot be null."
            );
        }

        this.deliveryManager = deliveryManager;
        this.orderHistory = orderHistory;
    }

    // Get delivery status
    public String getDeliveryStatus() {
        return deliveryManager.getDeliveryStatus();
    }

    // Update delivery status
    public boolean updateStatus(String newStatus) {

        if (newStatus == null || newStatus.trim().isEmpty()) {
            return false;
        }

        deliveryManager.updateDeliveryStatus(newStatus.trim());

        return true;
    }

    // Check whether delivery is completed
    public boolean isDelivered() {
        return deliveryManager.isDelivered();
    }

    // Get delivery details for the configured delivery
    public String getTrackingDetails() {
        return deliveryManager.getDeliveryDetails();
    }

    // Get delivery details only when the requested order matches
    public String getTrackingDetails(String orderId) {
        if (orderId == null || orderId.trim().isEmpty()) {
            return "Invalid order ID.";
        }
        if (!orderExists(orderId.trim())) {
            return "Order not found.";
        }
        if (!deliveryManager.getOrderId().equalsIgnoreCase(orderId.trim())) {
            return "Delivery tracking is not available for this order.";
        }
        return deliveryManager.getDeliveryDetails();
    }

    // Find an order using its ID
    public Order findOrder(String orderId) {

        if (orderId == null || orderId.trim().isEmpty()) {
            return null;
        }

        return orderHistory.searchOrder(orderId.trim());
    }

    // Check whether an order exists
    public boolean orderExists(String orderId) {
        return findOrder(orderId) != null;
    }
}
