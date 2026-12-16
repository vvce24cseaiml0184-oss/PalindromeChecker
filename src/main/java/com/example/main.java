
package com.example;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        PalindromeChecker checker = new PalindromeChecker();

        System.out.println("=== Palindrome Checker ===");
        System.out.print("Enter a word or number: ");

        String input = scanner.nextLine();

        if (checker.isPalindrome(input)) {
            System.out.println(input + " is a Palindrome!");
        } else {
            System.out.println(input + " is NOT a Palindrome!");
        }

        scanner.close();
    }
}
