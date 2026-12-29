
package com.smartcart;

public class DashboardStatistics {

    private ProductManager productManager;
    private InventoryManager inventoryManager;
    private ShoppingCart shoppingCart;
    private OrderManager orderManager;

    public DashboardStatistics(
            ProductManager productManager,
            InventoryManager inventoryManager,
            ShoppingCart shoppingCart,
            OrderManager orderManager) {

        this.productManager = productManager;
        this.inventoryManager = inventoryManager;
        this.shoppingCart = shoppingCart;
        this.orderManager = orderManager;
    }

    // Get total number of products
    public int getTotalProducts() {

        return productManager.getTotalProducts();
    }

    // Get total available stock
    public int getTotalStock() {

        return inventoryManager.getTotalStock();
    }

    // Get total items in shopping cart
    public int getCartItemCount() {

        return shoppingCart.getItemCount();
    }

    // Get shopping cart total amount
    public double getCartTotal() {

        return shoppingCart.getTotal();
    }

    // Get number of pending orders
    public int getPendingOrders() {

        return orderManager.getPendingCount();
    }

    // Get number of completed orders
    public int getCompletedOrders() {

        return orderManager.getCompletedCount();
    }

    // Get complete dashboard summary
    public String getDashboardSummary() {

        return "Total Products: " + getTotalProducts()
                + "\nAvailable Stock: " + getTotalStock()
                + "\nCart Items: " + getCartItemCount()
                + "\nCart Total: Rs. " + getCartTotal()
                + "\nPending Orders: " + getPendingOrders()
                + "\nCompleted Orders: " + getCompletedOrders();
    }
}
