
package com.smartcart;

public class UserCategoryManager {

    private CategoryManager categoryManager;
    private ProductManager productManager;

    public UserCategoryManager(
            CategoryManager categoryManager,
            ProductManager productManager) {

        if (categoryManager == null || productManager == null) {
            throw new IllegalArgumentException(
                "Manager objects cannot be null."
            );
        }

        this.categoryManager = categoryManager;
        this.productManager = productManager;
    }

    // Get all categories
    public String[] getAllCategories() {
        return categoryManager.getAllCategories();
    }

    // Get total categories
    public int getCategoryCount() {
        return categoryManager.getCategoryCount();
    }

    // Check category existence
    public boolean categoryExists(String category) {

        if (category == null || category.trim().isEmpty()) {
            return false;
        }

        return categoryManager.containsCategory(category.trim());
    }

    // Get products by category
    public Product[] getProductsByCategory(String category) {

        if (!categoryExists(category)) {
            return new Product[0];
        }

        Product[] allProducts = productManager.getAllProducts();
        Product[] results = new Product[allProducts.length];

        int count = 0;

        for (Product product : allProducts) {

            if (product != null &&
                product.getCategory().equalsIgnoreCase(category.trim())) {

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

    // Get products count in a category
    public int getProductCount(String category) {
        return getProductsByCategory(category).length;
    }
}
