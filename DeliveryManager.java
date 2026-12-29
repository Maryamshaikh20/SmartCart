
package com.smartcart;

public class DeliveryManager {

    private String orderId;
    private String customerAddress;
    private String deliveryStatus;

    // Constructor
    public DeliveryManager(String orderId, String customerAddress) {

        this.orderId = orderId;
        this.customerAddress = customerAddress;
        this.deliveryStatus = "Processing";
    }

    // Update delivery status
    public void updateDeliveryStatus(String status) {

        if (status == null) {
            return;
        }

        if (status.equalsIgnoreCase("Processing")
                || status.equalsIgnoreCase("Packed")
                || status.equalsIgnoreCase("Shipped")
                || status.equalsIgnoreCase("Delivered")) {

            deliveryStatus = status;
        }
    }

    // Get order ID
    public String getOrderId() {
        return orderId;
    }

    // Get customer address
    public String getCustomerAddress() {
        return customerAddress;
    }

    // Get delivery status
    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    // Update customer address
    public void setCustomerAddress(String address) {

        if (address != null && !address.trim().isEmpty()) {
            customerAddress = address;
        }
    }

    // Check whether delivery is completed
    public boolean isDelivered() {

        return deliveryStatus.equalsIgnoreCase("Delivered");
    }

    // Generate delivery information
    public String getDeliveryDetails() {

        return "Order ID: " + orderId
                + "\nDelivery Address: " + customerAddress
                + "\nDelivery Status: " + deliveryStatus;
    }
}
