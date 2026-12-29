
package com.smartcart;

public class ProductSorter {

    // Sort products by price (Low to High)
    public Product[] sortByPriceAscending(Product[] products) {

        Product[] sorted = copyProducts(products);

        for (int i = 0; i < sorted.length - 1; i++) {

            for (int j = 0; j < sorted.length - i - 1; j++) {

                if (sorted[j].getPrice() > sorted[j + 1].getPrice()) {

                    Product temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        return sorted;
    }

    // Sort products by price (High to Low)
    public Product[] sortByPriceDescending(Product[] products) {

        Product[] sorted = copyProducts(products);

        for (int i = 0; i < sorted.length - 1; i++) {

            for (int j = 0; j < sorted.length - i - 1; j++) {

                if (sorted[j].getPrice() < sorted[j + 1].getPrice()) {

                    Product temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        return sorted;
    }

    // Sort products alphabetically by name
    public Product[] sortByName(Product[] products) {

        Product[] sorted = copyProducts(products);

        for (int i = 0; i < sorted.length - 1; i++) {

            for (int j = 0; j < sorted.length - i - 1; j++) {

                if (sorted[j].getName().compareToIgnoreCase(
                        sorted[j + 1].getName()) > 0) {

                    Product temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        return sorted;
    }

    // Create a copy so original product array is not changed
    private Product[] copyProducts(Product[] products) {

        if (products == null) {
            return new Product[0];
        }

        Product[] copy = new Product[products.length];

        for (int i = 0; i < products.length; i++) {
            copy[i] = products[i];
        }

        return copy;
    }
}
