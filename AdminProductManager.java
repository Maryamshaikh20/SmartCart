
package com.smartcart;

public class AdminProductManager {

    private ProductManager productManager;
    private CategoryManager categoryManager;

    public AdminProductManager(
            ProductManager productManager,
            CategoryManager categoryManager) {

        if (productManager == null || categoryManager == null) {
            throw new IllegalArgumentException(
                    "Managers cannot be null."
            );
        }

        this.productManager = productManager;
        this.categoryManager = categoryManager;
    }

    // Add product
    public boolean addProduct(Product product) {

        if (product == null) {
            return false;
        }

        if (!categoryManager.containsCategory(
                product.getCategory())) {
            return false;
        }

        return productManager.addProduct(product);
    }

    // Search product
    public Product searchProduct(String productId) {

        if (productId == null || productId.isBlank()) {
            return null;
        }

        return productManager.searchProduct(productId);
    }

    // Update product information
    public boolean updateProduct(
            String productId,
            String name,
            String category,
            double price,
            int stock,
            String emoji) {

        Product product = searchProduct(productId);

        if (product == null
                || name == null || name.isBlank()
                || category == null
                || !categoryManager.containsCategory(category)
                || !Double.isFinite(price) || price < 0
                || stock < 0) {
            return false;
        }

        product.setName(name.trim());
        product.setCategory(category.trim());
        product.setPrice(price);
        product.setStock(stock);

        if (emoji != null && !emoji.isBlank()) {
            product.setEmoji(emoji.trim());
        }

        return true;
    }

    // Delete product
    public boolean deleteProduct(String productId) {

        if (productId == null || productId.isBlank()) {
            return false;
        }

        return productManager.deleteProduct(productId);
    }

    // Get all products
    public Product[] getAllProducts() {
        return productManager.getAllProducts();
    }

    // Get total products
    public int getTotalProducts() {
        return productManager.getTotalProducts();
    }

    // Get products by category
    public Product[] getProductsByCategory(String category) {

        if (category == null || category.isBlank()) {
            return new Product[0];
        }

        Product[] allProducts = productManager.getAllProducts();

        int count = 0;

        for (Product product : allProducts) {
            if (product.getCategory()
                    .equalsIgnoreCase(category.trim())) {
                count++;
            }
        }

        Product[] result = new Product[count];

        int index = 0;

        for (Product product : allProducts) {
            if (product.getCategory()
                    .equalsIgnoreCase(category.trim())) {
                result[index++] = product;
            }
        }

        return result;
    }
}
