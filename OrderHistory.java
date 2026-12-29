
package com.smartcart;

public class OrderHistory {

    private Order[] orders;
    private int size;

    private static final int CAPACITY = 100;

    // Constructor
    public OrderHistory() {

        orders = new Order[CAPACITY];
        size = 0;
    }

    // Add completed order to history
    public void addOrder(Order order) {

        if (order == null || size >= CAPACITY) {
            return;
        }

        if (searchOrder(order.getOrderId()) != null) {
            return;
        }

        orders[size] = order;
        size++;
    }

    // Search order by ID
    public Order searchOrder(String orderId) {

        if (orderId == null || orderId.trim().isEmpty()) {
            return null;
        }

        for (int i = 0; i < size; i++) {

            if (orders[i].getOrderId()
                    .equalsIgnoreCase(orderId.trim())) {

                return orders[i];
            }
        }

        return null;
    }

    // Get all orders
    public Order[] getAllOrders() {

        Order[] result = new Order[size];

        for (int i = 0; i < size; i++) {
            result[i] = orders[i];
        }

        return result;
    }

    // Get total order count
    public int getOrderCount() {
        return size;
    }

    // Calculate total amount spent
    public double getTotalSpent() {

        double total = 0;

        for (int i = 0; i < size; i++) {
            total += orders[i].getTotalAmount();
        }

        return total;
    }

    // Check whether history is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Clear order history
    public void clearHistory() {

        for (int i = 0; i < size; i++) {
            orders[i] = null;
        }

        size = 0;
    }
}
