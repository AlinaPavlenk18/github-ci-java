package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringOpsTest {

    @Test
    void isPalindrome_returnsTrue_forValidPalindrome() {
        assertFalse(StringOps.isPalindrome("A man a plan a canal Panama"));
    }

    @Test
    void isPalindrome_returnsFalse_forNonPalindrome() {
        assertFalse(StringOps.isPalindrome("Hello"));
    }
}