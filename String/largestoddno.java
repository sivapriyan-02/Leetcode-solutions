class Solution {
    public String largestOddNumber(String s) {

        // Traverse the string from right to left
        for (int i = s.length() - 1; i >= 0; i--) {

            // Convert character into digit and check whether it is odd
            if ((s.charAt(i) - '0') % 2 != 0) {

                // Return substring from index 0 to i (i is excluded)
                return s.substring(0, i + 1);
            }
        }

        // If no odd digit is found, return empty string
        return "";
    }
}