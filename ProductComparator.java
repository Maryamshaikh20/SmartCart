
package com.smartcart;

public class ProductComparator {

    // Compare products by price
    public int compareByPrice(Product first, Product second) {

        if (first == null || second == null) {
            return 0;
        }

        return Double.compare(first.getPrice(), second.getPrice());
    }

    // Compare products by name
    public int compareByName(Product first, Product second) {

        if (first == null || second == null) {
            return 0;
        }

        return first.getName().compareToIgnoreCase(second.getName());
    }

    // Compare products by stock quantity
    public int compareByStock(Product first, Product second) {

        if (first == null || second == null) {
            return 0;
        }

        return Integer.compare(first.getStock(), second.getStock());
    }

    // Check whether two products are equal by ID
    public boolean areProductsEqual(Product first, Product second) {

        if (first == null || second == null) {
            return false;
        }

        return first.getId().equalsIgnoreCase(second.getId());
    }

    // Find the more expensive product
    public Product getMoreExpensive(Product first, Product second) {

        if (first == null) {
            return second;
        }

        if (second == null) {
            return first;
        }

        return first.getPrice() >= second.getPrice() ? first : second;
    }

    // Find the cheaper product
    public Product getCheaper(Product first, Product second) {

        if (first == null) {
            return second;
        }

        if (second == null) {
            return first;
        }

        return first.getPrice() <= second.getPrice() ? first : second;
    }
}
