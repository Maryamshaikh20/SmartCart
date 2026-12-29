
package com.smartcart;

import java.time.LocalDateTime;

public class Order {

    private String orderId;
    private Product[] products;
    private int[] quantities;
    private int itemCount;
    private double totalAmount;
    private String status;
    private LocalDateTime orderDate;

    // Constructor
    public Order(
            String orderId,
            Product[] products,
            int[] quantities,
            int itemCount) {

        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("Order ID cannot be empty.");
        }

        if (products == null || quantities == null) {
            throw new IllegalArgumentException("Products and quantities cannot be null.");
        }

        if (itemCount <= 0
                || itemCount > products.length
                || itemCount > quantities.length) {
            throw new IllegalArgumentException("Invalid order item count.");
        }

        this.orderId = orderId.trim();
        this.products = new Product[itemCount];
        this.quantities = new int[itemCount];

        this.itemCount = itemCount;
        this.totalAmount = 0;
        this.status = "Pending";
        this.orderDate = LocalDateTime.now();

        for (int i = 0; i < itemCount; i++) {

            if (products[i] == null || quantities[i] <= 0) {
                throw new IllegalArgumentException("Invalid product or quantity.");
            }

            this.products[i] = products[i];
            this.quantities[i] = quantities[i];

            this.totalAmount +=
                    products[i].getPrice() * quantities[i];
        }
    }

    // Get order ID
    public String getOrderId() {
        return orderId;
    }

    // Get ordered products
    public Product[] getProducts() {
        return products.clone();
    }

    // Get quantities
    public int[] getQuantities() {
        return quantities.clone();
    }

    // Get number of different products
    public int getItemCount() {
        return itemCount;
    }

    // Get total amount
    public double getTotalAmount() {
        return totalAmount;
    }

    // Get order status
    public String getStatus() {
        return status;
    }

    // Update order status
    public void setStatus(String status) {

        if (status != null && !status.trim().isEmpty()) {
            this.status = status.trim();
        }
    }

    // Get order date
    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    // Display order details
    public void displayOrder() {

        System.out.println("----------------------------");
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Date: " + orderDate);
        System.out.println("Order Status: " + status);
        System.out.println("Ordered Products:");

        for (int i = 0; i < itemCount; i++) {

            System.out.println(
                    products[i].getName()
                    + " | Quantity: " + quantities[i]
                    + " | Price: Rs. " + products[i].getPrice()
            );
        }

        System.out.println("Total Amount: Rs. " + totalAmount);
        System.out.println("----------------------------");
    }
}
