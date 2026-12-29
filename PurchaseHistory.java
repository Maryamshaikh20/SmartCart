
package com.smartcart;

public class PurchaseHistory {

    private Product[] purchasedProducts;
    private int[] purchaseCounts;
    private int size;
    private final int CAPACITY = 100;

    public PurchaseHistory() {
        purchasedProducts = new Product[CAPACITY];
        purchaseCounts = new int[CAPACITY];
        size = 0;
    }

    // Record a product purchase
    public void recordPurchase(Product product, int quantity) {

        if (product == null || quantity <= 0) {
            return;
        }

        // Check if product already exists in history
        for (int i = 0; i < size; i++) {

            if (purchasedProducts[i].getId().equals(product.getId())) {
                purchaseCounts[i] += quantity;
                return;
            }
        }

        // Add new product to history
        if (size < CAPACITY) {
            purchasedProducts[size] = product;
            purchaseCounts[size] = quantity;
            size++;
        }
    }

    // Get purchase count of a product
    public int getPurchaseCount(String productId) {

        for (int i = 0; i < size; i++) {

            if (purchasedProducts[i].getId().equals(productId)) {
                return purchaseCounts[i];
            }
        }

        return 0;
    }

    // Get all purchased products
    public Product[] getPurchasedProducts() {

        Product[] result = new Product[size];

        for (int i = 0; i < size; i++) {
            result[i] = purchasedProducts[i];
        }

        return result;
    }

    // Get products sorted by purchase count (highest first)
    public Product[] getMostPurchasedProducts() {

        Product[] sortedProducts = getPurchasedProducts();
        int[] sortedCounts = new int[size];

        for (int i = 0; i < size; i++) {
            sortedCounts[i] = purchaseCounts[i];
        }

        // Selection sort in descending order
        for (int i = 0; i < size - 1; i++) {

            int maxIndex = i;

            for (int j = i + 1; j < size; j++) {

                if (sortedCounts[j] > sortedCounts[maxIndex]) {
                    maxIndex = j;
                }
            }

            int tempCount = sortedCounts[i];
            sortedCounts[i] = sortedCounts[maxIndex];
            sortedCounts[maxIndex] = tempCount;

            Product tempProduct = sortedProducts[i];
            sortedProducts[i] = sortedProducts[maxIndex];
            sortedProducts[maxIndex] = tempProduct;
        }

        return sortedProducts;
    }

    // Get total different products in history
    public int getSize() {
        return size;
    }

    // Check whether history is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Clear purchase history
    public void clearHistory() {

        for (int i = 0; i < size; i++) {
            purchasedProducts[i] = null;
            purchaseCounts[i] = 0;
        }

        size = 0;
    }
}
