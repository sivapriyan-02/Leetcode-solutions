// Problem: 3. Longest Substring Without Repeating Characters
// Approach: Variable Size Sliding Window + HashSet
// Time Complexity: O(n) average
// Space Complexity: O(min(n, character set size))
// https://leetcode.com/problems/longest-substring-without-repeating-characters/

import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0, max = 0;
        HashSet<Character> set = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(ch);
            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}