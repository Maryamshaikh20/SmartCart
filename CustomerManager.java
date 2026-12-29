
package com.smartcart;

public class CustomerManager {

    private Customer[] customers;
    private int size;

    private static final int INITIAL_CAPACITY = 10;

    public CustomerManager() {
        customers = new Customer[INITIAL_CAPACITY];
        size = 0;
    }

    // Increase array capacity
    private void expandCapacity() {

        Customer[] newCustomers =
                new Customer[customers.length * 2];

        for (int i = 0; i < size; i++) {
            newCustomers[i] = customers[i];
        }

        customers = newCustomers;
    }

    // Add new customer
    public boolean addCustomer(Customer customer) {

        if (customer == null) {
            return false;
        }

        if (searchCustomer(customer.getCustomerId()) != null) {
            return false;
        }

        if (size == customers.length) {
            expandCapacity();
        }

        customers[size] = customer;
        size++;

        return true;
    }

    // Search customer by ID
    public Customer searchCustomer(String customerId) {

        if (customerId == null || customerId.isBlank()) {
            return null;
        }

        for (int i = 0; i < size; i++) {

            if (customers[i].getCustomerId()
                    .equalsIgnoreCase(customerId.trim())) {

                return customers[i];
            }
        }

        return null;
    }

    // Search customer by email
    public Customer searchByEmail(String email) {

        if (email == null || email.isBlank()) {
            return null;
        }

        for (int i = 0; i < size; i++) {

            if (customers[i].getEmail()
                    .equalsIgnoreCase(email.trim())) {

                return customers[i];
            }
        }

        return null;
    }

    // Get all customers
    public Customer[] getAllCustomers() {

        Customer[] result = new Customer[size];

        for (int i = 0; i < size; i++) {
            result[i] = customers[i];
        }

        return result;
    }

    // Update customer information
    public boolean updateCustomer(
            String customerId,
            String name,
            String email,
            String phone) {

        Customer customer = searchCustomer(customerId);

        if (customer == null) {
            return false;
        }

        try {

            customer.setName(name);
            customer.setEmail(email);
            customer.setPhone(phone);

            return true;

        } catch (IllegalArgumentException e) {

            return false;
        }
    }

    // Delete customer by ID
    public boolean deleteCustomer(String customerId) {

        if (customerId == null) {
            return false;
        }

        for (int i = 0; i < size; i++) {

            if (customers[i].getCustomerId()
                    .equalsIgnoreCase(customerId.trim())) {

                for (int j = i; j < size - 1; j++) {
                    customers[j] = customers[j + 1];
                }

                customers[size - 1] = null;
                size--;

                return true;
            }
        }

        return false;
    }

    // Get total customer count
    public int getCustomerCount() {
        return size;
    }

    // Get current array capacity
    public int getCapacity() {
        return customers.length;
    }

    // Check whether customer list is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Remove all customers
    public void clearCustomers() {

        for (int i = 0; i < size; i++) {
            customers[i] = null;
        }

        size = 0;
    }
}
