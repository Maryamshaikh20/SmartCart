
package com.smartcart;

public class UserPaymentManager {

    private PaymentManager paymentManager;
    private ShoppingCart shoppingCart;

    private String selectedPaymentMethod;

    public UserPaymentManager(
            PaymentManager paymentManager,
            ShoppingCart shoppingCart) {

        if (paymentManager == null || shoppingCart == null) {
            throw new IllegalArgumentException(
                "Payment objects cannot be null."
            );
        }

        this.paymentManager = paymentManager;
        this.shoppingCart = shoppingCart;
        this.selectedPaymentMethod = "";
    }

    // Select payment method
    public boolean selectPaymentMethod(String method) {

        if (method == null || method.trim().isEmpty()) {
            return false;
        }

        String paymentMethod = method.trim().toLowerCase();

        if (!paymentMethod.equals("cash")
                && !paymentMethod.equals("card")
                && !paymentMethod.equals("bank transfer")) {
            return false;
        }

        selectedPaymentMethod = paymentMethod;

        return true;
    }

    // Process payment
    public boolean processPayment() {

        if (shoppingCart.isEmpty()
                || selectedPaymentMethod.isEmpty()) {
            return false;
        }

        double amount = shoppingCart.getTotal();

        if (amount <= 0) {
            return false;
        }

        return paymentManager.processPayment(
            amount, selectedPaymentMethod
        );
    }

    // Get selected payment method
    public String getSelectedPaymentMethod() {
        return selectedPaymentMethod;
    }

    // Get payment amount
    public double getPaymentAmount() {
        return shoppingCart.getTotal();
    }

    // Check payment method selection
    public boolean hasSelectedPaymentMethod() {
        return !selectedPaymentMethod.isEmpty();
    }

    // Reset payment information
    public void resetPayment() {
        paymentManager.resetPayment();
        selectedPaymentMethod = "";
    }
}
