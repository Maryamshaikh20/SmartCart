
package com.smartcart;

public class UserRecentlyViewedSearchManager {

    private UserRecentlyViewedManager recentlyViewedManager;

    public UserRecentlyViewedSearchManager(
            UserRecentlyViewedManager recentlyViewedManager) {

        if (recentlyViewedManager == null) {
            throw new IllegalArgumentException(
                "RecentlyViewedManager cannot be null."
            );
        }

        this.recentlyViewedManager = recentlyViewedManager;
    }

    // Search recently viewed product by ID
    public Product searchById(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return null;
        }

        Product[] products = recentlyViewedManager.getRecentlyViewed();

        for (Product product : products) {

            if (product != null &&
                product.getId().equalsIgnoreCase(productId.trim())) {

                return product;
            }
        }

        return null;
    }

    // Search recently viewed products by name
    public Product[] searchByName(String productName) {

        if (productName == null || productName.trim().isEmpty()) {
            return new Product[0];
        }

        Product[] products = recentlyViewedManager.getRecentlyViewed();
        Product[] results = new Product[products.length];

        int count = 0;

        for (Product product : products) {

            if (product != null &&
                product.getName().toLowerCase().contains(
                    productName.trim().toLowerCase()
                )) {

                results[count] = product;
                count++;
            }
        }

        Product[] found = new Product[count];

        for (int i = 0; i < count; i++) {
            found[i] = results[i];
        }

        return found;
    }

    // Get total recently viewed products
    public int getTotalViewed() {
        return recentlyViewedManager.getCount();
    }

    // Check history
    public boolean hasRecentlyViewed() {
        return !recentlyViewedManager.isEmpty();
    }
}
