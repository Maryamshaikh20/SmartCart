
package com.smartcart;

public class CartValidator {

    private InventoryManager inventoryManager;

    public CartValidator(InventoryManager inventoryManager) {
        this.inventoryManager = inventoryManager;
    }

    // Check whether cart is empty
    public boolean isCartEmpty(ShoppingCart cart) {

        return cart == null || cart.isEmpty();
    }

    // Validate all products and their quantities
    public boolean validateCart(ShoppingCart cart) {

        if (cart == null || cart.isEmpty()) {
            return false;
        }

        Product[] products = cart.getProducts();

        for (int i = 0; i < products.length; i++) {

            int quantity = cart.getQuantity(products[i].getId());

            if (quantity <= 0) {
                return false;
            }

            if (!inventoryManager.hasEnoughStock(
                    products[i].getId(), quantity)) {
                return false;
            }
        }

        return true;
    }

    // Get validation message for checkout
    public String getValidationMessage(ShoppingCart cart) {

        if (cart == null || cart.isEmpty()) {
            return "Your shopping cart is empty.";
        }

        Product[] products = cart.getProducts();

        for (int i = 0; i < products.length; i++) {

            int quantity = cart.getQuantity(products[i].getId());

            if (quantity <= 0) {
                return "Invalid quantity for " + products[i].getName();
            }

            if (!inventoryManager.hasEnoughStock(
                    products[i].getId(), quantity)) {

                return "Not enough stock for "
                        + products[i].getName()
                        + ". Available stock: "
                        + inventoryManager.getAvailableStock(
                                products[i].getId());
            }
        }

        return "Cart is ready for checkout.";
    }
}
