
package com.smartcart;

public class ProductFilter {

    // Filter products by category
    public Product[] filterByCategory(Product[] products, String category) {

        if (products == null || category == null) {
            return new Product[0];
        }

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getCategory().equalsIgnoreCase(category)) {
                count++;
            }
        }

        Product[] filtered = new Product[count];
        int index = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getCategory().equalsIgnoreCase(category)) {
                filtered[index] = products[i];
                index++;
            }
        }

        return filtered;
    }

    // Filter products within a price range
    public Product[] filterByPrice(Product[] products,
                                   double minimumPrice,
                                   double maximumPrice) {

        if (products == null || minimumPrice < 0
                || maximumPrice < minimumPrice) {
            return new Product[0];
        }

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getPrice() >= minimumPrice
                    && products[i].getPrice() <= maximumPrice) {
                count++;
            }
        }

        Product[] filtered = new Product[count];
        int index = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getPrice() >= minimumPrice
                    && products[i].getPrice() <= maximumPrice) {

                filtered[index] = products[i];
                index++;
            }
        }

        return filtered;
    }

    // Filter products that are currently in stock
    public Product[] filterAvailableProducts(Product[] products) {

        if (products == null) {
            return new Product[0];
        }

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getStock() > 0) {
                count++;
            }
        }

        Product[] filtered = new Product[count];
        int index = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getStock() > 0) {
                filtered[index] = products[i];
                index++;
            }
        }

        return filtered;
    }
}
