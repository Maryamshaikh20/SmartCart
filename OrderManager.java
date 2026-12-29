
package com.smartcart;

public class OrderManager {

    private OrderQueue orderQueue;
    private Order[] completedOrders;
    private int completedCount;
    private int orderCounter;

    private static final int MAX_COMPLETED_ORDERS = 100;

    public OrderManager() {

        orderQueue = new OrderQueue();
        completedOrders = new Order[MAX_COMPLETED_ORDERS];

        completedCount = 0;
        orderCounter = 1;
    }

    // Create a new order
    public Order createOrder(ShoppingCart cart) {

        if (cart == null || cart.isEmpty()) {
            return null;
        }

        Product[] products = cart.getProducts();

        if (products.length == 0) {
            return null;
        }

        int itemCount = products.length;
        int[] quantities = new int[itemCount];

        for (int i = 0; i < itemCount; i++) {

            if (products[i] == null) {
                return null;
            }

            quantities[i] = cart.getQuantity(
                    products[i].getId()
            );

            if (quantities[i] <= 0) {
                return null;
            }
        }

        String orderId = String.format(
                "ORD-%03d", orderCounter
        );

        Order order = new Order(
                orderId,
                products,
                quantities,
                itemCount
        );

        orderQueue.enqueue(order);

        orderCounter++;

        return order;
    }

    // Process next order
    public Order processNextOrder() {

        if (orderQueue.isEmpty()) {
            return null;
        }

        if (completedCount >= completedOrders.length) {
            return null;
        }

        Order order = orderQueue.dequeue();

        if (order == null) {
            return null;
        }

        order.setStatus("Completed");

        completedOrders[completedCount] = order;
        completedCount++;

        return order;
    }

    // Get next pending order
    public Order getNextOrder() {
        return orderQueue.peek();
    }

    // Get pending order count
    public int getPendingCount() {
        return orderQueue.getSize();
    }

    // Get completed order count
    public int getCompletedCount() {
        return completedCount;
    }

    // Get all completed orders
    public Order[] getCompletedOrders() {

        Order[] result = new Order[completedCount];

        for (int i = 0; i < completedCount; i++) {
            result[i] = completedOrders[i];
        }

        return result;
    }

    // Display pending orders
    public void displayPendingOrders() {
        orderQueue.displayQueue();
    }

    // Display completed orders
    public void displayCompletedOrders() {

        if (completedCount == 0) {
            System.out.println("No completed orders.");
            return;
        }

        for (int i = 0; i < completedCount; i++) {
            completedOrders[i].displayOrder();
        }
    }

    // Check pending orders
    public boolean hasPendingOrders() {
        return !orderQueue.isEmpty();
    }
}
