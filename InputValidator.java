
package com.smartcart;

public class InputValidator {

    // Check empty or blank text
    public boolean isEmpty(String value) {

        return value == null || value.trim().isEmpty();
    }

    // Validate product name
    public boolean isValidProductName(String name) {

        return !isEmpty(name);
    }

    // Validate product price
    public boolean isValidPrice(double price) {

        return price >= 0;
    }

    // Validate product quantity
    public boolean isValidQuantity(int quantity) {

        return quantity > 0;
    }

    // Validate email address
    public boolean isValidEmail(String email) {

        if (isEmpty(email)) {
            return false;
        }

        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    // Validate phone number
    public boolean isValidPhone(String phone) {

        if (isEmpty(phone)) {
            return false;
        }

        String cleanedPhone = phone.replaceAll("[\\s-]", "");

        return cleanedPhone.matches("\\+?[0-9]{10,15}");
    }

    // Validate product ID
    public boolean isValidProductId(String productId) {

        return !isEmpty(productId);
    }

    // Validate price range
    public boolean isValidPriceRange(
            double minimum, double maximum) {

        return minimum >= 0 && maximum >= minimum;
    }

    // Validate customer name
    public boolean isValidCustomerName(String name) {

        return !isEmpty(name)
                && name.trim().length() >= 2;
    }
}
