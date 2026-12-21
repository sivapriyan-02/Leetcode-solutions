/*
 * LeetCode 7 - Reverse Integer
 *
 * Concept: Integer manipulation and overflow handling
 *
 * Approach:
 * 1. Convert the number to a positive number.
 * 2. Extract the last digit using % 10.
 * 3. Check for integer overflow.
 * 4. Append the digit using rev * 10 + no.
 * 5. Remove the last digit using / 10.
 * 6. Restore the original sign.
 *
 * Time Complexity: O(log |n|) for nonzero n
 * Space Complexity: O(1)
 */

class Solution {
    public int reverse(int n) {

        // Math.abs() cannot represent Integer.MIN_VALUE
        if (n == Integer.MIN_VALUE) {
            return 0;
        }

        int ni = Math.abs(n), no = 0, rev = 0;

        while (ni > 0) {

            // Extract the last digit
            no = ni % 10;

            // Check overflow before multiplying by 10
            if (rev > Integer.MAX_VALUE / 10 ||
               (rev == Integer.MAX_VALUE / 10 && no > 7)) {
                return 0;
            }

            // Append the extracted digit
            rev = rev * 10 + no;

            // Remove the last digit
            ni = ni / 10;
        }

        // Restore the original sign
        if (n < 0) {
            return -rev;
        }

        return rev;
    }
}