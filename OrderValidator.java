
package com.smartcart;

public class OrderValidator {

    // Check whether an order is valid
    public boolean isValidOrder(Order order) {

        if (order == null) {
            return false;
        }

        Product[] products = order.getProducts();
        int[] quantities = order.getQuantities();

        if (products == null || quantities == null) {
            return false;
        }

        int itemCount = order.getItemCount();

        if (itemCount <= 0
                || itemCount > products.length
                || itemCount > quantities.length) {
            return false;
        }

        for (int i = 0; i < itemCount; i++) {

            if (products[i] == null || quantities[i] <= 0) {
                return false;
            }
        }

        return Double.isFinite(order.getTotalAmount())
                && order.getTotalAmount() > 0;
    }

    // Validate shopping cart
    public boolean canPlaceOrder(ShoppingCart cart) {

        if (cart == null || cart.isEmpty()) {
            return false;
        }

        double total = cart.getTotal();

        if (!Double.isFinite(total) || total <= 0) {
            return false;
        }

        for (Product product : cart.getProducts()) {

            if (product == null
                    || product.getStock() < cart.getQuantity(product.getId())) {
                return false;
            }
        }

        return true;
    }

    // Get validation message
    public String getValidationMessage(Order order) {

        if (order == null) {
            return "Order information is missing.";
        }

        if (order.getItemCount() <= 0) {
            return "Order must contain at least one product.";
        }

        if (!isValidOrder(order)) {
            return "Order information is invalid.";
        }

        return "Order is valid.";
    }
}
