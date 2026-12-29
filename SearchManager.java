
package com.smartcart;

public class SearchManager {

    private ProductManager productManager;

    public SearchManager(ProductManager productManager) {
        this.productManager = productManager;
    }

    // Search product by ID using Hash Table
    public Product searchById(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return null;
        }

        return productManager.searchProduct(productId.trim());
    }

    // Search product by exact name
    public Product searchByName(String productName) {

        if (productName == null || productName.trim().isEmpty()) {
            return null;
        }

        Product[] products = productManager.getAllProducts();

        for (int i = 0; i < products.length; i++) {

            if (products[i].getName().equalsIgnoreCase(
                    productName.trim())) {

                return products[i];
            }
        }

        return null;
    }

    // Search products containing a keyword
    public Product[] searchByKeyword(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return new Product[0];
        }

        Product[] products = productManager.getAllProducts();

        String searchText = keyword.trim().toLowerCase();

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getName().toLowerCase().contains(searchText)
                    || products[i].getCategory().toLowerCase()
                    .contains(searchText)) {

                count++;
            }
        }

        Product[] results = new Product[count];
        int index = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getName().toLowerCase().contains(searchText)
                    || products[i].getCategory().toLowerCase()
                    .contains(searchText)) {

                results[index] = products[i];
                index++;
            }
        }

        return results;
    }
}
