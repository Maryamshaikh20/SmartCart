
package com.smartcart;

public class AdminDashboardStatistics {

    private ProductManager productManager;
    private CustomerManager customerManager;
    private OrderHistory orderHistory;
    private InventoryManager inventoryManager;

    public AdminDashboardStatistics(
            ProductManager productManager,
            CustomerManager customerManager,
            OrderHistory orderHistory,
            InventoryManager inventoryManager) {

        if (productManager == null
                || customerManager == null
                || orderHistory == null
                || inventoryManager == null) {

            throw new IllegalArgumentException(
                    "Dashboard managers cannot be null."
            );
        }

        this.productManager = productManager;
        this.customerManager = customerManager;
        this.orderHistory = orderHistory;
        this.inventoryManager = inventoryManager;
    }

    // Total products
    public int getTotalProducts() {
        return productManager.getTotalProducts();
    }

    // Total customers
    public int getTotalCustomers() {
        return customerManager.getCustomerCount();
    }

    // Total orders
    public int getTotalOrders() {
        return orderHistory.getOrderCount();
    }

    // Total sales
    public double getTotalSales() {
        return orderHistory.getTotalSpent();
    }

    // Available stock
    public int getAvailableStock() {
        return inventoryManager.getTotalStock();
    }

    // Get complete dashboard summary
    public String generateDashboardReport() {

        StringBuilder report = new StringBuilder();

        report.append("========== ADMIN DASHBOARD ==========\n\n");

        report.append("Total Products: ")
                .append(getTotalProducts())
                .append("\n");

        report.append("Total Customers: ")
                .append(getTotalCustomers())
                .append("\n");

        report.append("Total Orders: ")
                .append(getTotalOrders())
                .append("\n");

        report.append("Total Sales: Rs. ")
                .append(String.format("%.2f", getTotalSales()))
                .append("\n");

        report.append("Available Stock: ")
                .append(getAvailableStock())
                .append("\n");

        report.append("=====================================");

        return report.toString();
    }
}
