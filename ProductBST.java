
package com.smartcart;

public class ProductBST {

    private static class Node {
        Product product;
        Node left;
        Node right;

        Node(Product product) {
            this.product = product;
            left = null;
            right = null;
        }
    }

    private Node root;
    private int size;

    public ProductBST() {
        root = null;
        size = 0;
    }

    // Insert product into BST
    public void insert(Product product) {

        root = insertNode(root, product);
    }

    private Node insertNode(Node current, Product product) {

        if (current == null) {
            size++;
            return new Node(product);
        }

        if (compare(product, current.product) < 0) {
            current.left = insertNode(current.left, product);
        } else {
            current.right = insertNode(current.right, product);
        }

        return current;
    }

    // Compare products by price and then ID
    private int compare(Product first, Product second) {

        int priceComparison = Double.compare(
            first.getPrice(),
            second.getPrice()
        );

        if (priceComparison != 0) {
            return priceComparison;
        }

        return first.getId().compareToIgnoreCase(
            second.getId()
        );
    }

    // Get products in sorted order
    public Product[] getSortedProducts(boolean descending) {

        Product[] result = new Product[size];
        int[] index = {0};

        if (descending) {
            reverseOrder(root, result, index);
        } else {
            ascendingOrder(root, result, index);
        }

        return result;
    }

    // Left - Root - Right
    private void ascendingOrder(
        Node current,
        Product[] result,
        int[] index
    ) {

        if (current == null) {
            return;
        }

        ascendingOrder(current.left, result, index);

        result[index[0]] = current.product;
        index[0]++;

        ascendingOrder(current.right, result, index);
    }

    // Right - Root - Left
    private void reverseOrder(
        Node current,
        Product[] result,
        int[] index
    ) {

        if (current == null) {
            return;
        }

        reverseOrder(current.right, result, index);

        result[index[0]] = current.product;
        index[0]++;

        reverseOrder(current.left, result, index);
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return root == null;
    }
}
