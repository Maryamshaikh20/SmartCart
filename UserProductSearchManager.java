
package com.smartcart;

public class UserProductSearchManager {

    private ProductManager productManager;

    public UserProductSearchManager(ProductManager productManager) {

        if (productManager == null) {
            throw new IllegalArgumentException(
                "ProductManager cannot be null."
            );
        }

        this.productManager = productManager;
    }

    // Search product by ID
    public Product searchById(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return null;
        }

        return productManager.searchProduct(productId.trim());
    }

    // Search products by name using Linear Search
    public Product[] searchByName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return new Product[0];
        }

        Product[] products = productManager.getAllProducts();

        Product[] results = new Product[products.length];

        int count = 0;

        for (Product product : products) {

            if (product != null
                    && product.getName().toLowerCase()
                    .contains(name.trim().toLowerCase())) {

                results[count++] = product;
            }
        }

        return copyResults(results, count);
    }

    // Search products by category
    public Product[] searchByCategory(String category) {

        if (category == null || category.trim().isEmpty()) {
            return new Product[0];
        }

        Product[] products = productManager.getAllProducts();

        Product[] results = new Product[products.length];

        int count = 0;

        for (Product product : products) {

            if (product != null
                    && product.getCategory().equalsIgnoreCase(
                        category.trim())) {

                results[count++] = product;
            }
        }

        return copyResults(results, count);
    }

    // Search products within a price range
    public Product[] searchByPriceRange(
            double minimumPrice,
            double maximumPrice) {

        if (minimumPrice < 0 || maximumPrice < minimumPrice) {
            return new Product[0];
        }

        Product[] products = productManager.getAllProducts();

        Product[] results = new Product[products.length];

        int count = 0;

        for (Product product : products) {

            if (product != null
                    && product.getPrice() >= minimumPrice
                    && product.getPrice() <= maximumPrice) {

                results[count++] = product;
            }
        }

        return copyResults(results, count);
    }

    // Copy matching results
    private Product[] copyResults(Product[] products, int count) {

        Product[] result = new Product[count];

        for (int i = 0; i < count; i++) {
            result[i] = products[i];
        }

        return result;
    }
}
