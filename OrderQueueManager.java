
package com.smartcart;

public class OrderQueueManager {

    private OrderQueue orderQueue;

    public OrderQueueManager(OrderQueue orderQueue) {
        if (orderQueue == null) {
            throw new IllegalArgumentException("OrderQueue cannot be null.");
        }

        this.orderQueue = orderQueue;
    }

    // Add order to queue
    public void addOrder(Order order) {
        if (order != null) {
            orderQueue.enqueue(order);
        }
    }

    // Process next order
    public Order processNextOrder() {
        if (orderQueue.isEmpty()) {
            return null;
        }

        Order order = orderQueue.dequeue();

        if (order != null) {
            order.setStatus("Processing");
        }

        return order;
    }

    // View next order without removing it
    public Order getNextOrder() {
        return orderQueue.peek();
    }

    // Get pending order count
    public int getPendingOrderCount() {
        return orderQueue.getSize();
    }

    // Check whether queue is empty
    public boolean isQueueEmpty() {
        return orderQueue.isEmpty();
    }

    // Display pending orders
    public void displayPendingOrders() {
        orderQueue.displayQueue();
    }

    // Clear queue
    public void clearQueue() {
        orderQueue.clear();
    }
}
