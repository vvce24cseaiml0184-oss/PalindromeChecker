
package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PalindromeCheckerTest {

    PalindromeChecker checker = new PalindromeChecker();

    @Test
    void testPalindromeWord() {
        assertTrue(checker.isPalindrome("madam"));
    }

    @Test
    void testNonPalindromeWord() {
        assertFalse(checker.isPalindrome("hello"));
    }

    @Test
    void testPalindromeNumber() {
        assertTrue(checker.isPalindrome("121"));
    }

    @Test
    void testPalindromeWithSpacesAndSpecialCharacters() {
        assertTrue(checker.isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    void testEmptyInput() {
        assertThrows(IllegalArgumentException.class,
                () -> checker.isPalindrome(""));
    }

    @Test
    void testNullInput() {
        assertThrows(IllegalArgumentException.class,
                () -> checker.isPalindrome(null));
    }

    @Test
    void testOnlySpecialCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> checker.isPalindrome("!!!"));
    }
}
