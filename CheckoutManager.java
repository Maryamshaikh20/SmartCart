
package com.smartcart;

import java.util.Locale;

public class CheckoutManager {

    private ShoppingCart cart;
    private OrderManager orderManager;
    private PaymentManager paymentManager;
    private OrderValidator orderValidator;
    private ActivityLogger activityLogger;
    private OrderHistory orderHistory;

    // Original constructor
    public CheckoutManager(
            ShoppingCart cart,
            OrderManager orderManager,
            PaymentManager paymentManager,
            OrderValidator orderValidator,
            ActivityLogger activityLogger) {

        this(
                cart,
                orderManager,
                paymentManager,
                orderValidator,
                activityLogger,
                null
        );
    }

    // Constructor with OrderHistory integration
    public CheckoutManager(
            ShoppingCart cart,
            OrderManager orderManager,
            PaymentManager paymentManager,
            OrderValidator orderValidator,
            ActivityLogger activityLogger,
            OrderHistory orderHistory) {

        if (cart == null || orderManager == null
                || paymentManager == null
                || orderValidator == null
                || activityLogger == null) {

            throw new IllegalArgumentException(
                    "Checkout components cannot be null."
            );
        }

        this.cart = cart;
        this.orderManager = orderManager;
        this.paymentManager = paymentManager;
        this.orderValidator = orderValidator;
        this.activityLogger = activityLogger;
        this.orderHistory = orderHistory;
    }

    // Process checkout
    public String checkout(String paymentMethod) {

        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            return "Please select a payment method.";
        }

        if (!orderValidator.canPlaceOrder(cart)) {
            return "Checkout failed: Your cart is empty or invalid.";
        }

        double totalAmount = cart.getTotal();

        if (!Double.isFinite(totalAmount) || totalAmount <= 0) {
            return "Checkout failed: Invalid order amount.";
        }

        // Process simulated payment
        if (!paymentManager.processPayment(
                totalAmount, paymentMethod.trim())) {

            return "Payment failed. Please try again.";
        }

        // Create order
        Order order = orderManager.createOrder(cart);

        if (order == null) {

            paymentManager.resetPayment();

            return "Order could not be created.";
        }

        // Save order in history
        if (orderHistory != null) {
            orderHistory.addOrder(order);
        }

        // Log successful order
        activityLogger.logActivity(
                "Order " + order.getOrderId() + " placed successfully."
        );

        // Clear cart after successful checkout
        cart.clearCart();

        return "Checkout successful!\n"
                + "Order ID: " + order.getOrderId()
                + "\nTotal: Rs. "
                + String.format(Locale.US, "%.2f", totalAmount)
                + "\nPayment: " + paymentManager.getPaymentStatus();
    }

    // Get payment details
    public String getPaymentDetails() {
        return paymentManager.getPaymentSummary();
    }

    // Get checkout amount
    public double getCheckoutAmount() {
        return cart.getTotal();
    }

    // Get last payment status
    public String getPaymentStatus() {
        return paymentManager.getPaymentStatus();
    }
}
