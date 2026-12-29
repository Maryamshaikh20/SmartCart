
package com.smartcart;

public class ShoppingCart {

    // Singly Linked List Node
    private static class Node {

        Product product;
        int quantity;
        Node next;

        Node(Product product) {
            this.product = product;
            this.quantity = 1;
            this.next = null;
        }
    }

    private Node head;

    // Add product to cart
    public void addProduct(Product product) {

        if (product == null || product.getId() == null) {
            return;
        }

        if (product.getStock() <= 0) {
            return;
        }

        Node current = head;

        while (current != null) {

            if (current.product.getId().equalsIgnoreCase(product.getId())) {

                if (current.quantity < product.getStock()) {
                    current.quantity++;
                }

                return;
            }

            current = current.next;
        }

        Node newNode = new Node(product);
        newNode.next = head;
        head = newNode;
    }

    // Remove product completely
    public boolean removeProduct(String id) {

        if (id == null || id.trim().isEmpty()) {
            return false;
        }

        Node current = head;
        Node previous = null;

        while (current != null) {

            if (current.product.getId().equalsIgnoreCase(id.trim())) {

                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }

                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    // Increase quantity
    public void increaseQuantity(String id) {

        if (id == null || id.trim().isEmpty()) {
            return;
        }

        Node current = head;

        while (current != null) {

            if (current.product.getId().equalsIgnoreCase(id.trim())) {

                if (current.quantity < current.product.getStock()) {
                    current.quantity++;
                }

                return;
            }

            current = current.next;
        }
    }

    // Decrease quantity
    public void decreaseQuantity(String id) {

        if (id == null || id.trim().isEmpty()) {
            return;
        }

        Node current = head;

        while (current != null) {

            if (current.product.getId().equalsIgnoreCase(id.trim())) {

                current.quantity--;

                if (current.quantity <= 0) {
                    removeProduct(id);
                }

                return;
            }

            current = current.next;
        }
    }

    // Calculate total price
    public double getTotal() {

        double total = 0;
        Node current = head;

        while (current != null) {

            total += current.product.getPrice() * current.quantity;
            current = current.next;
        }

        return total;
    }

    // Count total quantities
    public int getItemCount() {

        int count = 0;
        Node current = head;

        while (current != null) {

            count += current.quantity;
            current = current.next;
        }

        return count;
    }

    // Check whether cart is empty
    public boolean isEmpty() {
        return head == null;
    }

    // Get all cart products
    public Product[] getProducts() {

        int count = 0;
        Node current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        Product[] products = new Product[count];

        current = head;
        int index = 0;

        while (current != null) {
            products[index++] = current.product;
            current = current.next;
        }

        return products;
    }

    // Get product quantity
    public int getQuantity(String id) {

        if (id == null || id.trim().isEmpty()) {
            return 0;
        }

        Node current = head;

        while (current != null) {

            if (current.product.getId().equalsIgnoreCase(id.trim())) {
                return current.quantity;
            }

            current = current.next;
        }

        return 0;
    }

    // Clear entire cart
    public void clearCart() {
        head = null;
    }
}
