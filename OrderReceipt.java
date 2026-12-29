
package com.smartcart;

public class OrderReceipt {

    // Generate receipt for an order
    public String generateReceipt(Order order) {

        if (order == null) {
            return "No order available.";
        }

        StringBuilder receipt = new StringBuilder();

        receipt.append("====================================\n");
        receipt.append("          SMART CART RECEIPT        \n");
        receipt.append("====================================\n");

        receipt.append("Order ID: ")
                .append(order.getOrderId())
                .append("\n");

        receipt.append("Order Date: ")
                .append(order.getOrderDate())
                .append("\n");

        receipt.append("Status: ")
                .append(order.getStatus())
                .append("\n");

        receipt.append("------------------------------------\n");
        receipt.append("Product        Qty       Amount\n");
        receipt.append("------------------------------------\n");

        Product[] products = order.getProducts();
        int[] quantities = order.getQuantities();

        for (int i = 0; i < products.length; i++) {

            double amount = products[i].getPrice() * quantities[i];

            receipt.append(products[i].getName())
                    .append(" | ")
                    .append(quantities[i])
                    .append(" | Rs. ")
                    .append(String.format("%.2f", amount))
                    .append("\n");
        }

        receipt.append("------------------------------------\n");

        receipt.append("TOTAL AMOUNT: Rs. ")
                .append(String.format("%.2f", order.getTotalAmount()))
                .append("\n");

        receipt.append("====================================\n");
        receipt.append("       THANK YOU FOR SHOPPING!      \n");
        receipt.append("====================================\n");

        return receipt.toString();
    }
}
