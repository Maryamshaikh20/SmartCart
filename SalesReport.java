
package com.smartcart;

public class SalesReport {

    private OrderHistory orderHistory;

    public SalesReport(OrderHistory orderHistory) {
        this.orderHistory = orderHistory;
    }

    // Get total completed orders
    public int getTotalOrders() {

        return orderHistory.getOrderCount();
    }

    // Calculate total sales
    public double getTotalSales() {

        return orderHistory.getTotalSpent();
    }

    // Calculate average order value
    public double getAverageOrderValue() {

        int totalOrders = getTotalOrders();

        if (totalOrders == 0) {
            return 0;
        }

        return getTotalSales() / totalOrders;
    }

    // Find highest value order
    public Order getHighestValueOrder() {

        Order[] orders = orderHistory.getAllOrders();

        if (orders.length == 0) {
            return null;
        }

        Order highestOrder = orders[0];

        for (int i = 1; i < orders.length; i++) {

            if (orders[i].getTotalAmount()
                    > highestOrder.getTotalAmount()) {

                highestOrder = orders[i];
            }
        }

        return highestOrder;
    }

    // Generate complete sales report
    public String generateReport() {

        StringBuilder report = new StringBuilder();

        report.append("================================\n");
        report.append("          SALES REPORT          \n");
        report.append("================================\n");

        report.append("Total Orders: ")
                .append(getTotalOrders())
                .append("\n");

        report.append("Total Sales: Rs. ")
                .append(String.format("%.2f", getTotalSales()))
                .append("\n");

        report.append("Average Order Value: Rs. ")
                .append(String.format("%.2f", getAverageOrderValue()))
                .append("\n");

        Order highest = getHighestValueOrder();

        if (highest != null) {

            report.append("Highest Order: ")
                    .append(highest.getOrderId())
                    .append("\n");

            report.append("Highest Amount: Rs. ")
                    .append(String.format("%.2f",
                            highest.getTotalAmount()))
                    .append("\n");

        } else {

            report.append("No completed orders available.\n");
        }

        report.append("================================\n");

        return report.toString();
    }
}
