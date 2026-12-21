/*
 * LeetCode 9 - Palindrome Number
 *
 * Concept: Digit manipulation and number reversal
 * Approach: Reverse the number and compare it
 * with the original number.
 *
 * Time Complexity: O(log n) for positive n
 * Space Complexity: O(1)
 */

class Solution {
    public boolean isPalindrome(int n) {

        // Preserve the original number
        int dup = n, no = 0, rev = 0;

        // Negative numbers are not palindromes
        if (n < 0) {
            return false;
        }

        while (dup > 0) {

            // Extract the last digit
            no = dup % 10;

            // Build the reversed number
            rev = rev * 10 + no;

            // Remove the last digit
            dup = dup / 10;
        }

        // Compare original and reversed numbers
        if (rev == n) {
            return true;
        } else {
            return false;
        }
    }
}