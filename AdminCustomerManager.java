
package com.smartcart;

public class AdminCustomerManager {

    private CustomerManager customerManager;
    private CustomerValidator customerValidator;

    public AdminCustomerManager(CustomerManager customerManager) {

        if (customerManager == null) {
            throw new IllegalArgumentException(
                "CustomerManager cannot be null."
            );
        }

        this.customerManager = customerManager;
        this.customerValidator = new CustomerValidator();
    }

    // Get all customers
    public Customer[] getAllCustomers() {
        return customerManager.getAllCustomers();
    }

    // Search customer by ID
    public Customer searchCustomer(String customerId) {

        if (customerId == null || customerId.trim().isEmpty()) {
            return null;
        }

        return customerManager.searchCustomer(customerId.trim());
    }

    // Search customer by email
    public Customer searchCustomerByEmail(String email) {

        if (!customerValidator.isValidEmail(email)) {
            return null;
        }

        return customerManager.searchByEmail(email.trim());
    }

    // Add customer
    public boolean addCustomer(Customer customer) {

        if (customer == null) {
            return false;
        }

        if (!customerValidator.validateCustomer(customer)) {
            return false;
        }

        if (customerManager.searchCustomer(
                customer.getCustomerId()) != null) {
            return false;
        }

        if (customerManager.searchByEmail(
                customer.getEmail()) != null) {
            return false;
        }

        return customerManager.addCustomer(customer);
    }

    // Update customer details
    public boolean updateCustomer(
            String customerId,
            String name,
            String email,
            String phone) {

        if (customerId == null || customerId.trim().isEmpty()) {
            return false;
        }

        if (!customerValidator.isValidName(name)
                || !customerValidator.isValidEmail(email)
                || !customerValidator.isValidPhone(phone)) {
            return false;
        }

        Customer existing = customerManager.searchCustomer(
            customerId.trim()
        );

        if (existing == null) {
            return false;
        }

        Customer emailOwner = customerManager.searchByEmail(
            email.trim()
        );

        if (emailOwner != null
                && !emailOwner.getCustomerId().equals(customerId)) {
            return false;
        }

        return customerManager.updateCustomer(
            customerId.trim(),
            name.trim(),
            email.trim(),
            phone.trim()
        );
    }

    // Delete customer
    public boolean deleteCustomer(String customerId) {

        if (customerId == null || customerId.trim().isEmpty()) {
            return false;
        }

        return customerManager.deleteCustomer(customerId.trim());
    }

    // Total customers
    public int getTotalCustomers() {
        return customerManager.getCustomerCount();
    }

    // Generate customer report
    public String generateCustomerReport() {

        Customer[] customers = getAllCustomers();

        StringBuilder report = new StringBuilder();

        report.append("========== CUSTOMER REPORT ==========\n");
        report.append("Total Customers: ")
              .append(getTotalCustomers())
              .append("\n\n");

        for (Customer customer : customers) {

            if (customer != null) {
                report.append("Customer ID: ")
                      .append(customer.getCustomerId())
                      .append("\n");

                report.append("Name: ")
                      .append(customer.getName())
                      .append("\n");

                report.append("Email: ")
                      .append(customer.getEmail())
                      .append("\n");

                report.append("Phone: ")
                      .append(customer.getPhone())
                      .append("\n");

                report.append("-------------------------------------\n");
            }
        }

        return report.toString();
    }
}
