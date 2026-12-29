
package com.smartcart;

public class AdminReportManager {

    private ProductManager productManager;
    private CustomerManager customerManager;
    private OrderHistory orderHistory;
    private InventoryManager inventoryManager;

    public AdminReportManager(
            ProductManager productManager,
            CustomerManager customerManager,
            OrderHistory orderHistory,
            InventoryManager inventoryManager) {

        if (productManager == null
                || customerManager == null
                || orderHistory == null
                || inventoryManager == null) {

            throw new IllegalArgumentException(
                "Manager objects cannot be null."
            );
        }

        this.productManager = productManager;
        this.customerManager = customerManager;
        this.orderHistory = orderHistory;
        this.inventoryManager = inventoryManager;
    }

    // Generate sales report
    public String generateSalesReport() {

        StringBuilder report = new StringBuilder();

        report.append("========== SALES REPORT ==========\n");

        report.append("Total Orders: ")
              .append(orderHistory.getOrderCount())
              .append("\n");

        report.append("Total Sales: Rs. ")
              .append(String.format("%.2f",
                  orderHistory.getTotalSpent()))
              .append("\n");

        return report.toString();
    }

    // Generate product report
    public String generateProductReport() {

        Product[] products = productManager.getAllProducts();

        StringBuilder report = new StringBuilder();

        report.append("========== PRODUCT REPORT ==========\n");
        report.append("Total Products: ")
              .append(products.length)
              .append("\n\n");

        for (Product product : products) {

            if (product != null) {
                report.append(product.getId())
                      .append(" | ")
                      .append(product.getName())
                      .append(" | ")
                      .append(product.getCategory())
                      .append(" | Rs. ")
                      .append(product.getPrice())
                      .append(" | Stock: ")
                      .append(product.getStock())
                      .append("\n");
            }
        }

        return report.toString();
    }

    // Generate customer report
    public String generateCustomerReport() {

        Customer[] customers = customerManager.getAllCustomers();

        StringBuilder report = new StringBuilder();

        report.append("========== CUSTOMER REPORT ==========\n");
        report.append("Total Customers: ")
              .append(customerManager.getCustomerCount())
              .append("\n\n");

        for (Customer customer : customers) {

            if (customer != null) {
                report.append(customer.getCustomerId())
                      .append(" | ")
                      .append(customer.getName())
                      .append(" | ")
                      .append(customer.getEmail())
                      .append("\n");
            }
        }

        return report.toString();
    }

    // Generate inventory report
    public String generateInventoryReport() {

        StringBuilder report = new StringBuilder();

        report.append("========== INVENTORY REPORT ==========\n");

        report.append("Total Products: ")
              .append(productManager.getTotalProducts())
              .append("\n");

        report.append("Total Stock: ")
              .append(inventoryManager.getTotalStock())
              .append("\n");

        report.append("Available Stock: ")
              .append(inventoryManager.getTotalStock())
              .append("\n");

        return report.toString();
    }

    // Generate complete admin report
    public String generateCompleteReport() {

        StringBuilder report = new StringBuilder();

        report.append("SMART CART - ADMIN REPORT\n\n");

        report.append(generateSalesReport()).append("\n");
        report.append(generateProductReport()).append("\n");
        report.append(generateCustomerReport()).append("\n");
        report.append(generateInventoryReport());

        return report.toString();
    }
}
