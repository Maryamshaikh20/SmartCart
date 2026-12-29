
package com.smartcart;

public class UserRecentlyViewedManager {

    private Product[] recentlyViewed;
    private int count;
    private static final int MAX_SIZE = 10;

    public UserRecentlyViewedManager() {
        recentlyViewed = new Product[MAX_SIZE];
        count = 0;
    }

    // Add recently viewed product
    public void addRecentlyViewed(Product product) {

        if (product == null) {
            return;
        }

        // Remove duplicate product
        for (int i = 0; i < count; i++) {

            if (recentlyViewed[i].getId()
                    .equalsIgnoreCase(product.getId())) {

                for (int j = i; j < count - 1; j++) {
                    recentlyViewed[j] = recentlyViewed[j + 1];
                }

                recentlyViewed[count - 1] = null;
                count--;
                break;
            }
        }

        // Remove oldest product if array is full
        if (count == MAX_SIZE) {

            for (int i = 0; i < count - 1; i++) {
                recentlyViewed[i] = recentlyViewed[i + 1];
            }

            recentlyViewed[count - 1] = null;
            count--;
        }

        // Add latest product at the end
        recentlyViewed[count] = product;
        count++;
    }

    // Get recently viewed products (latest first)
    public Product[] getRecentlyViewed() {

        Product[] result = new Product[count];

        for (int i = 0; i < count; i++) {
            result[i] = recentlyViewed[count - 1 - i];
        }

        return result;
    }

    public int getCount() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public void clearHistory() {
        for (int i = 0; i < count; i++) {
            recentlyViewed[i] = null;
        }

        count = 0;
    }
}
