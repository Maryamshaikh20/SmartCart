
package com.smartcart;

import java.util.Locale;

public class CustomerProfile {

    private Customer customer;
    private OrderHistory orderHistory;
    private Wishlist wishlist;

    public CustomerProfile(
            Customer customer,
            OrderHistory orderHistory,
            Wishlist wishlist) {

        if (customer == null || orderHistory == null || wishlist == null) {
            throw new IllegalArgumentException(
                    "Customer, OrderHistory and Wishlist cannot be null."
            );
        }

        this.customer = customer;
        this.orderHistory = orderHistory;
        this.wishlist = wishlist;
    }

    // Get customer information
    public Customer getCustomer() {
        return customer;
    }

    // Get order history manager
    public OrderHistory getOrderHistoryManager() {
        return orderHistory;
    }

    // Get wishlist manager
    public Wishlist getWishlist() {
        return wishlist;
    }

    // Update customer information
    public boolean updateCustomer(
            String name,
            String email,
            String phone) {

        CustomerValidator validator = new CustomerValidator();

        if (!validator.isValidName(name)) {
            return false;
        }

        if (!validator.isValidEmail(email)) {
            return false;
        }

        if (!validator.isValidPhone(phone)) {
            return false;
        }

        try {

            customer.setName(name.trim());
            customer.setEmail(email.trim());
            customer.setPhone(phone.trim());

            return true;

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    // Get shopping history
    public Order[] getOrderHistory() {
        return orderHistory.getAllOrders();
    }

    // Get wishlist products
    public Product[] getWishlistProducts() {
        return wishlist.getAllProducts();
    }

    // Get total orders
    public int getTotalOrders() {
        return orderHistory.getOrderCount();
    }

    // Get total amount spent
    public double getTotalSpent() {
        return orderHistory.getTotalSpent();
    }

    // Get wishlist item count
    public int getWishlistCount() {
        return wishlist.getSize();
    }

    // Generate customer profile
    public String generateProfile() {

        StringBuilder profile = new StringBuilder();

        profile.append("========== CUSTOMER PROFILE ==========\n");

        profile.append("Customer ID: ")
                .append(customer.getCustomerId()).append("\n");

        profile.append("Name: ")
                .append(customer.getName()).append("\n");

        profile.append("Email: ")
                .append(customer.getEmail()).append("\n");

        profile.append("Phone: ")
                .append(customer.getPhone()).append("\n");

        profile.append("Total Orders: ")
                .append(getTotalOrders()).append("\n");

        profile.append("Total Spent: Rs. ")
                .append(String.format(
                        Locale.US,
                        "%.2f",
                        getTotalSpent()
                ))
                .append("\n");

        profile.append("Wishlist Items: ")
                .append(getWishlistCount()).append("\n");

        profile.append("======================================");

        return profile.toString();
    }
}
