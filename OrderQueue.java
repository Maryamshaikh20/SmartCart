
package com.smartcart;

public class OrderQueue {

    // Linked List Node
    private static class Node {

        Order order;
        Node next;

        Node(Order order) {
            this.order = order;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    // Constructor
    public OrderQueue() {

        front = null;
        rear = null;
        size = 0;
    }

    // Add order at rear
    public void enqueue(Order order) {

        if (order == null) {
            return;
        }

        Node newNode = new Node(order);

        if (isEmpty()) {

            front = newNode;
            rear = newNode;

        } else {

            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }

    // Remove first order
    public Order dequeue() {

        if (isEmpty()) {
            return null;
        }

        Order removedOrder = front.order;

        front = front.next;

        if (front == null) {
            rear = null;
        }

        size--;

        return removedOrder;
    }

    // View first order
    public Order peek() {

        if (isEmpty()) {
            return null;
        }

        return front.order;
    }

    // Check empty queue
    public boolean isEmpty() {
        return size == 0;
    }

    // Get queue size
    public int getSize() {
        return size;
    }

    // Display pending orders
    public void displayQueue() {

        if (isEmpty()) {

            System.out.println("No orders in the queue.");
            return;
        }

        Node current = front;

        System.out.println("Order Processing Queue:");

        while (current != null) {

            System.out.println(
                    "Order ID: " + current.order.getOrderId()
                    + " | Status: " + current.order.getStatus()
            );

            current = current.next;
        }
    }

    // Clear queue
    public void clear() {

        front = null;
        rear = null;
        size = 0;
    }
}
