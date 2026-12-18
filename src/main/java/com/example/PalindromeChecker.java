
package com.example;

public class PalindromeChecker {

    public boolean isPalindrome(String input) {

        // Check for empty or null input
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Input cannot be empty!");
        }

        // Remove spaces and special characters
        String cleaned = input.toLowerCase().replaceAll("[^a-z0-9]", "");

        // Check if input contains valid characters
        if (cleaned.isEmpty()) {
            throw new IllegalArgumentException("Enter valid letters or numbers!");
        }

        // Reverse the input
        String reversed = new StringBuilder(cleaned).reverse().toString();

        return cleaned.equals(reversed);
    }
}
