
package com.smartcart;

public class Customer {

    private String customerId;
    private String name;
    private String email;
    private String phone;

    // Constructor
    public Customer(String customerId, String name,
                    String email, String phone) {

        setCustomerId(customerId);
        setName(name);
        setEmail(email);
        setPhone(phone);
    }

    // Getters
    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // Setters
    public void setCustomerId(String customerId) {

        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException(
                    "Customer ID cannot be empty."
            );
        }

        this.customerId = customerId.trim();
    }

    public void setName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Customer name cannot be empty."
            );
        }

        this.name = name.trim();
    }

    public void setEmail(String email) {

        if (email == null ||
                !email.trim().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
                )) {

            throw new IllegalArgumentException(
                    "Please enter a valid email address."
            );
        }

        this.email = email.trim();
    }

    public void setPhone(String phone) {

        if (phone == null ||
                !phone.trim().matches("[0-9+()\\- ]{7,20}")) {

            throw new IllegalArgumentException(
                    "Please enter a valid phone number."
            );
        }

        this.phone = phone.trim();
    }

    // Display customer information
    public String getCustomerDetails() {

        return "Customer ID: " + customerId
                + "\nName: " + name
                + "\nEmail: " + email
                + "\nPhone: " + phone;
    }

    @Override
    public String toString() {
        return name + " (" + customerId + ")";
    }
}
