// Problem: 643. Maximum Average Subarray I
// Approach: Fixed Size Sliding Window
// Time Complexity: O(n)
// Space Complexity: O(1)
// https://leetcode.com/problems/maximum-average-subarray-i/

public class leet643 {
    public static void main(String[] args) {

        int[] arr = {4, 3, 2, 1, 3};
        int k = 3, win = 0;

        for (int i = 0; i < k; i++) {
            win += arr[i];
        }

        double awin = (double) win / k;
        double max = awin;

        for (int i = k; i < arr.length; i++) {
            win = win - arr[i - k] + arr[i];
            awin = (double) win / k;
            max = Math.max(awin, max);
        }

        System.out.println("Max: " + max);
    }
}