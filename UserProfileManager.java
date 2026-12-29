
package com.smartcart;

public class UserProfileManager {

    private CustomerManager customerManager;
    private CustomerValidator customerValidator;

    public UserProfileManager(CustomerManager customerManager) {

        if (customerManager == null) {
            throw new IllegalArgumentException(
                "CustomerManager cannot be null."
            );
        }

        this.customerManager = customerManager;
        this.customerValidator = new CustomerValidator();
    }

    // Get current user's profile
    public Customer getProfile(String customerId) {

        if (customerId == null || customerId.trim().isEmpty()) {
            return null;
        }

        return customerManager.searchCustomer(customerId.trim());
    }

    // Update profile
    public boolean updateProfile(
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

    // Get profile details
    public String getProfileDetails(String customerId) {

        Customer customer = getProfile(customerId);

        if (customer == null) {
            return "Customer profile not found.";
        }

        StringBuilder details = new StringBuilder();

        details.append("========== MY PROFILE ==========\n");

        details.append("Customer ID: ")
               .append(customer.getCustomerId())
               .append("\n");

        details.append("Name: ")
               .append(customer.getName())
               .append("\n");

        details.append("Email: ")
               .append(customer.getEmail())
               .append("\n");

        details.append("Phone: ")
               .append(customer.getPhone())
               .append("\n");

        return details.toString();
    }

    // Check profile existence
    public boolean profileExists(String customerId) {
        return getProfile(customerId) != null;
    }
}
