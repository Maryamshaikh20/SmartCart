
package com.smartcart;

public class CustomerValidator {

    // Validate customer name
    public boolean isValidName(String name) {

        if (name == null || name.isBlank()) {
            return false;
        }

        return name.trim().length() >= 2;
    }

    // Validate email address
    public boolean isValidEmail(String email) {

        if (email == null || email.isBlank()) {
            return false;
        }

        String cleanedEmail = email.trim();

        return cleanedEmail.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        );
    }

    // Validate phone number
    public boolean isValidPhone(String phone) {

        if (phone == null || phone.isBlank()) {
            return false;
        }

        String value = phone.trim();
        if (!value.matches("[+0-9()\\s-]+")) {
            return false;
        }

        String digitsOnly = value.replaceAll("[^0-9]", "");
        return digitsOnly.length() >= 10 && digitsOnly.length() <= 15
                && (!value.contains("+") || value.indexOf('+') == 0);
    }

    // Validate complete customer information
    public boolean validateCustomer(Customer customer) {

        if (customer == null) {
            return false;
        }

        return isValidName(customer.getName())
                && isValidEmail(customer.getEmail())
                && isValidPhone(customer.getPhone());
    }

    // Get validation message
    public String getValidationMessage(Customer customer) {

        if (customer == null) {
            return "Customer information is missing.";
        }

        if (!isValidName(customer.getName())) {
            return "Please enter a valid customer name (minimum 2 characters).";
        }

        if (!isValidEmail(customer.getEmail())) {
            return "Please enter a valid email address.";
        }

        if (!isValidPhone(customer.getPhone())) {
            return "Please enter a valid phone number (10-15 digits).";
        }

        return "Customer information is valid.";
    }
}
