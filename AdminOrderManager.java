
package com.smartcart;

public class AdminOrderManager {

    private OrderManager orderManager;
    private OrderHistory orderHistory;

    public AdminOrderManager(
            OrderManager orderManager,
            OrderHistory orderHistory) {

        if (orderManager == null || orderHistory == null) {
            throw new IllegalArgumentException(
                    "Order managers cannot be null."
            );
        }

        this.orderManager = orderManager;
        this.orderHistory = orderHistory;
    }

    // Get all completed orders
    public Order[] getAllOrders() {
        return orderHistory.getAllOrders();
    }

    // Search order by ID
    public Order searchOrder(String orderId) {

        if (orderId == null || orderId.isBlank()) {
            return null;
        }

        return orderHistory.searchOrder(orderId.trim());
    }

    // Process next pending order
    public boolean processNextOrder() {

        if (!orderManager.hasPendingOrders()) {
            return false;
        }

        orderManager.processNextOrder();

        return true;
    }

    // Get pending order count
    public int getPendingOrderCount() {
        return orderManager.getPendingCount();
    }

    // Get completed order count
    public int getCompletedOrderCount() {
        return orderHistory.getOrderCount();
    }

    // Get total sales
    public double getTotalSales() {
        return orderHistory.getTotalSpent();
    }

    // Generate order report
    public String generateOrderReport() {

        StringBuilder report = new StringBuilder();

        report.append("========== ORDER REPORT ==========\n\n");

        report.append("Pending Orders: ")
                .append(getPendingOrderCount())
                .append("\n");

        report.append("Completed Orders: ")
                .append(getCompletedOrderCount())
                .append("\n");

        report.append("Total Sales: Rs. ")
                .append(String.format("%.2f", getTotalSales()))
                .append("\n");

        report.append("=================================");

        return report.toString();
    }
}
