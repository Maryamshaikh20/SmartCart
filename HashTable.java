
package com.smartcart;

public class HashTable {

    // Linked List Node
    private static class Node {

        Product product;
        Node next;

        Node(Product product) {
            this.product = product;
            this.next = null;
        }
    }

    private Node[] table;
    private int capacity;
    private int size;

    // Constructor
    public HashTable(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "HashTable capacity must be greater than zero."
            );
        }

        this.capacity = capacity;
        this.table = new Node[capacity];
        this.size = 0;
    }

    // Hash Function
    private int hash(String id) {

        int hashValue = 0;

        for (int i = 0; i < id.length(); i++) {
            hashValue = 31 * hashValue + id.charAt(i);
        }

        return Math.floorMod(hashValue, capacity);
    }

    // Insert Product
    public void insert(Product product) {

        if (product == null
                || product.getId() == null
                || product.getId().trim().isEmpty()) {
            return;
        }

        String id = product.getId().trim();
        int index = hash(id);

        Node current = table[index];

        while (current != null) {

            if (current.product.getId().equalsIgnoreCase(id)) {
                current.product = product;
                return;
            }

            current = current.next;
        }

        Node newNode = new Node(product);
        newNode.next = table[index];
        table[index] = newNode;

        size++;
    }

    // Search Product by ID
    public Product search(String id) {

        if (id == null || id.trim().isEmpty()) {
            return null;
        }

        id = id.trim();

        int index = hash(id);
        Node current = table[index];

        while (current != null) {

            if (current.product.getId().equalsIgnoreCase(id)) {
                return current.product;
            }

            current = current.next;
        }

        return null;
    }

    // Get All Products
    public Product[] getAllProducts() {

        Product[] products = new Product[size];
        int position = 0;

        for (int i = 0; i < capacity; i++) {

            Node current = table[i];

            while (current != null) {

                products[position++] = current.product;
                current = current.next;
            }
        }

        return products;
    }

    // Get Total Products
    public int getSize() {
        return size;
    }

    // Delete Product
    public boolean delete(String id) {

        if (id == null || id.trim().isEmpty()) {
            return false;
        }

        id = id.trim();

        int index = hash(id);

        Node current = table[index];
        Node previous = null;

        while (current != null) {

            if (current.product.getId().equalsIgnoreCase(id)) {

                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;
                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }
}
