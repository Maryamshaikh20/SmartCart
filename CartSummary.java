package com.smartcart;

public class CartSummary {

    private ShoppingCart cart;

    public CartSummary(ShoppingCart cart) {
        this.cart = cart;
    }

    // Get total number of different products
    public int getUniqueProductCount() {
        return cart.getItemCount();
    }

    // Get total quantity of all products
    public int getTotalQuantity() {

        int totalQuantity = 0;

        Product[] products = cart.getProducts();

        for (Product product : products) {
            totalQuantity += cart.getQuantity(product.getId());
        }

        return totalQuantity;
    }

    // Get total cart price
    public double getSubtotal() {
        return cart.getTotal();
    }

    // Check whether cart is empty
    public boolean isCartEmpty() {
        return cart.isEmpty();
    }

    // Generate cart summary
    public String generateSummary() {

        if (cart.isEmpty()) {
            return "Your shopping cart is empty.";
        }

        StringBuilder summary = new StringBuilder();

        summary.append("========== CART SUMMARY ==========\n");

        Product[] products = cart.getProducts();

        for (Product product : products) {

            int quantity = cart.getQuantity(product.getId());

            double itemTotal = product.getPrice() * quantity;

            summary.append(product.getName())
                    .append(" x ")
                    .append(quantity)
                    .append(" = Rs. ")
                    .append(String.format("%.2f", itemTotal))
                    .append("\n");
        }

        summary.append("----------------------------------\n");
        summary.append("Unique Products: ")
                .append(getUniqueProductCount())
                .append("\n");

        summary.append("Total Quantity: ")
                .append(getTotalQuantity())
                .append("\n");

        summary.append("Subtotal: Rs. ")
                .append(String.format("%.2f", getSubtotal()))
                .append("\n");

        summary.append("==================================");

        return summary.toString();
    }
}