
package com.smartcart;

public class ProductCatalog {

    private ProductManager productManager;
    private CategoryManager categoryManager;
    private ProductFilter productFilter;

    public ProductCatalog(ProductManager productManager,
                          CategoryManager categoryManager) {

        if (productManager == null || categoryManager == null) {
            throw new IllegalArgumentException(
                "ProductManager and CategoryManager cannot be null."
            );
        }

        this.productManager = productManager;
        this.categoryManager = categoryManager;
        this.productFilter = new ProductFilter();
    }

    // Add a new category
    public boolean addCategory(String category) {
        return categoryManager.addCategory(category);
    }

    // Get all available categories
    public String[] getCategories() {
        return categoryManager.getAllCategories();
    }

    // Get products of a specific category
    public Product[] getProductsByCategory(String category) {

        return productFilter.filterByCategory(
            productManager.getAllProducts(),
            category
        );
    }

    // Get all products
    public Product[] getAllProducts() {
        return productManager.getAllProducts();
    }

    // Search product by ID
    public Product searchProduct(String productId) {
        return productManager.searchProduct(productId);
    }

    // Get total number of products
    public int getProductCount() {
        return productManager.getTotalProducts();
    }

    // Check whether category exists
    public boolean categoryExists(String category) {
        return categoryManager.containsCategory(category);
    }
}
