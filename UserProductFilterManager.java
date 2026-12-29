
package com.smartcart;

public class UserProductFilterManager {

    private ProductManager productManager;

    public UserProductFilterManager(ProductManager productManager) {

        if (productManager == null) {
            throw new IllegalArgumentException(
                "ProductManager cannot be null."
            );
        }

        this.productManager = productManager;
    }

    // Filter products by price range
    public Product[] filterByPrice(double minPrice, double maxPrice) {

        if (minPrice < 0 || maxPrice < minPrice) {
            return new Product[0];
        }

        Product[] products = productManager.getAllProducts();
        Product[] results = new Product[products.length];

        int count = 0;

        for (Product product : products) {

            if (product != null &&
                product.getPrice() >= minPrice &&
                product.getPrice() <= maxPrice) {

                results[count++] = product;
            }
        }

        return copyResults(results, count);
    }

    // Filter products by category
    public Product[] filterByCategory(String category) {

        if (category == null || category.trim().isEmpty()) {
            return new Product[0];
        }

        Product[] products = productManager.getAllProducts();
        Product[] results = new Product[products.length];

        int count = 0;

        for (Product product : products) {

            if (product != null &&
                product.getCategory().equalsIgnoreCase(category.trim())) {

                results[count++] = product;
            }
        }

        return copyResults(results, count);
    }

    // Filter available products
    public Product[] filterAvailableProducts() {

        Product[] products = productManager.getAllProducts();
        Product[] results = new Product[products.length];

        int count = 0;

        for (Product product : products) {

            if (product != null && product.getStock() > 0) {
                results[count++] = product;
            }
        }

        return copyResults(results, count);
    }

    // Filter products by minimum rating is not included here.
    // Create an exact-size result array.
    private Product[] copyResults(Product[] results, int count) {

        Product[] found = new Product[count];

        for (int i = 0; i < count; i++) {
            found[i] = results[i];
        }

        return found;
    }
}
