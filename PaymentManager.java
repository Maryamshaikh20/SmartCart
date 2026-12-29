
package com.smartcart;

import java.util.Locale;

public class PaymentManager {

    private String paymentMethod;
    private String paymentStatus;
    private double paidAmount;

    // Constructor
    public PaymentManager() {

        paymentMethod = "Cash on Delivery";
        paymentStatus = "Pending";
        paidAmount = 0;
    }

    // Process simulated payment
    public boolean processPayment(double amount, String method) {

        if (!Double.isFinite(amount) || amount <= 0
                || method == null || method.trim().isEmpty()) {

            paymentStatus = "Failed";
            paidAmount = 0;

            return false;
        }

        paymentMethod = method.trim();
        paidAmount = amount;
        paymentStatus = "Successful";

        return true;
    }

    // Reset payment information
    public void resetPayment() {

        paymentMethod = "Cash on Delivery";
        paymentStatus = "Pending";
        paidAmount = 0;
    }

    // Get payment method
    public String getPaymentMethod() {
        return paymentMethod;
    }

    // Get payment status
    public String getPaymentStatus() {
        return paymentStatus;
    }

    // Get paid amount
    public double getPaidAmount() {
        return paidAmount;
    }

    // Generate payment summary
    public String getPaymentSummary() {

        return "Payment Method: " + paymentMethod
                + "\nPayment Status: " + paymentStatus
                + "\nPaid Amount: Rs. "
                + String.format(Locale.US, "%.2f", paidAmount);
    }
}
