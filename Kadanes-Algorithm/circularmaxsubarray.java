// Problem: 918. Maximum Sum Circular Subarray
// Approach: Kadane's Algorithm
// Time Complexity: O(n)
// Space Complexity: O(1)
// https://leetcode.com/problems/maximum-sum-circular-subarray/

public class circularmaxsubarray {
    public static void main(String[] args) {

        int[] nums = {2, 3, 4, -6, 19};

        int cmax = nums[0], cmin = nums[0];
        int max = nums[0], min = nums[0];
        int total = nums[0];

        for (int i = 1; i < nums.length; i++) {

            cmax = Math.max(nums[i], cmax + nums[i]);
            max = Math.max(cmax, max);

            cmin = Math.min(nums[i], nums[i] + cmin);
            min = Math.min(min, cmin);

            total += nums[i];
        }

        if (max < 0) {
            System.out.println("sum: " + max);
            return;
        }

        System.out.println("sum: " + Math.max(max, total - min));
    }
}