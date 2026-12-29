
package com.smartcart;

public class UserCartSummaryManager {

    private ShoppingCart shoppingCart;

    public UserCartSummaryManager(ShoppingCart shoppingCart) {

        if (shoppingCart == null) {
            throw new IllegalArgumentException(
                "ShoppingCart cannot be null."
            );
        }

        this.shoppingCart = shoppingCart;
    }

    // Get all cart products
    public Product[] getCartProducts() {
        return shoppingCart.getProducts();
    }

    // Get quantity of a product
    public int getProductQuantity(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return 0;
        }

        return shoppingCart.getQuantity(productId.trim());
    }

    // Get total cart items
    public int getTotalItems() {
        return shoppingCart.getItemCount();
    }

    // Get total cart price
    public double getTotalPrice() {
        return shoppingCart.getTotal();
    }

    // Check if cart is empty
    public boolean isEmpty() {
        return shoppingCart.isEmpty();
    }

    // Generate cart summary
    public String generateSummary() {

        StringBuilder report = new StringBuilder();

        report.append("========== SHOPPING CART SUMMARY ==========\n");

        Product[] products = shoppingCart.getProducts();

        if (products == null || products.length == 0) {
            report.append("Your shopping cart is empty.\n");
            return report.toString();
        }

        for (Product product : products) {

            if (product != null) {

                int quantity = shoppingCart.getQuantity(
                    product.getId()
                );

                report.append("Product: ")
                      .append(product.getName())
                      .append("\n");

                report.append("Quantity: ")
                      .append(quantity)
                      .append("\n");

                report.append("Price: Rs. ")
                      .append(product.getPrice())
                      .append("\n");

                report.append("-------------------------------------------\n");
            }
        }

        report.append("Total Items: ")
              .append(getTotalItems())
              .append("\n");

        report.append("Grand Total: Rs. ")
              .append(String.format("%.2f", getTotalPrice()))
              .append("\n");

        report.append("===========================================\n");

        return report.toString();
    }
}
