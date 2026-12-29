
package com.smartcart;

public class AdminCategoryManager {

    private CategoryManager categoryManager;
    private ProductManager productManager;

    public AdminCategoryManager(
            CategoryManager categoryManager,
            ProductManager productManager) {

        if (categoryManager == null || productManager == null) {
            throw new IllegalArgumentException(
                    "Managers cannot be null."
            );
        }

        this.categoryManager = categoryManager;
        this.productManager = productManager;
    }

    // Add new category
    public boolean addCategory(String categoryName) {

        if (categoryName == null || categoryName.isBlank()) {
            return false;
        }

        return categoryManager.addCategory(categoryName.trim());
    }

    // Check category
    public boolean categoryExists(String categoryName) {

        if (categoryName == null || categoryName.isBlank()) {
            return false;
        }

        return categoryManager.containsCategory(
                categoryName.trim()
        );
    }

    // Delete category
    public boolean deleteCategory(String categoryName) {

        if (!categoryExists(categoryName)) {
            return false;
        }

        // Do not delete a category containing products
        Product[] products = productManager.getAllProducts();

        for (Product product : products) {

            if (product.getCategory()
                    .equalsIgnoreCase(categoryName.trim())) {
                return false;
            }
        }

        return categoryManager.removeCategory(
                categoryName.trim()
        );
    }

    // Get all categories
    public String[] getAllCategories() {
        return categoryManager.getAllCategories();
    }

    // Get total categories
    public int getCategoryCount() {
        return categoryManager.getCategoryCount();
    }

    // Get category by index
    public String getCategory(int index) {
        return categoryManager.getCategory(index);
    }

    // Get product count in a category
    public int getProductCount(String categoryName) {

        if (!categoryExists(categoryName)) {
            return 0;
        }

        int count = 0;

        Product[] products = productManager.getAllProducts();

        for (Product product : products) {

            if (product.getCategory()
                    .equalsIgnoreCase(categoryName.trim())) {
                count++;
            }
        }

        return count;
    }
}
