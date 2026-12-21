/*
 * Problem: Armstrong Number
 *
 * Example: 153 = 1^3 + 5^3 + 3^3
 *
 * Concept: Digit extraction, counting digits and powers
 *
 * Approach:
 * 1. Count the number of digits.
 * 2. Extract each digit using modulo.
 * 3. Raise each digit to the power of the digit count.
 * 4. Add the values and compare with the original number.
 *
 * Time Complexity: O(log n) for positive n
 * Space Complexity: O(1)
 */

class Solution {
    public boolean isArmstrong(int n) {

        int k = 0, dup = n;
        long arm = 0;

        // Count the number of digits
        while (dup > 0) {
            dup = dup / 10;
            k++;
        }

        // Restore the original number
        dup = n;

        while (dup > 0) {

            // Extract the last digit
            int ni = dup % 10;

            // Calculate power and add to the sum
            arm += (long) Math.pow(ni, k);

            // Remove the last digit
            dup = dup / 10;
        }

        // Check whether the number is Armstrong
        if (arm == n) {
            return true;
        } else {
            return false;
        }
    }
}