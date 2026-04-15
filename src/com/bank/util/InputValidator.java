package com.bank.util;

/**
 * InputValidator for validating user inputs like age and phone format.
 */
public class InputValidator {

    public static boolean isValidAge(int age) {
        return age >= 18;
    }

    public static boolean isValidPhone(String phone) {
        // Simple 10-digit validation
        return phone != null && phone.matches("\\d{10}");
    }

    public static boolean isValidName(String name) {
        return name != null && name.trim().length() >= 2;
    }
}
