
package com.smartcart;

public class PopularProductManager {

    private MaxHeap maxHeap;

    public PopularProductManager() {
        maxHeap = new MaxHeap();
    }

    // Add product with popularity score
    public void addPopularProduct(Product product, int popularity) {

        if (product == null || popularity < 0) {
            return;
        }

        if (product.getId() == null ||
                product.getId().trim().isEmpty()) {
            return;
        }

        maxHeap.addProduct(product, popularity);
    }

    // Get most popular product
    public Product getMostPopularProduct() {
        return maxHeap.getMostPopular();
    }

    // Remove most popular product
    public Product removeMostPopularProduct() {
        return maxHeap.removeMostPopular();
    }

    // Get popularity score
    public int getPopularity(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return 0;
        }

        return maxHeap.getPopularity(productId.trim());
    }

    // Get all popular products in descending order
    public Product[] getPopularProducts() {
        return maxHeap.getPopularProducts();
    }

    // Get number of popular products
    public int getPopularProductCount() {
        return maxHeap.getSize();
    }

    // Check whether heap is empty
    public boolean isEmpty() {
        return maxHeap.isEmpty();
    }
}
