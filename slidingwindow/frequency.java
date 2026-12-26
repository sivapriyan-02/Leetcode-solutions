import java.util.*;

class Solution {
    public int maxFrequency(int[] arr, int k) {

        Arrays.sort(arr); // Sort the array in ascending order

        int occ = 0;      // Stores maximum frequency
        int i = 0;        // Left pointer
        long windowsum = 0; // Sum of current window

        for (int j = 0; j < arr.length; j++) {

            windowsum += arr[j]; // Add new element to window

            long target = arr[j];       // Rightmost element is target
            long windowsize = j - i + 1; // Current window size

            // Calculate operations needed to make all elements equal to target
            long op = (target * windowsize) - windowsum;

            // Shrink window if operations exceed k
            while (op > k) {

                windowsum -= arr[i]; // Remove leftmost element
                i++;                 // Move left pointer

                windowsize = j - i + 1;

                // Recalculate operations after shrinking
                op = (target * windowsize) - windowsum;
            }

            // Update maximum frequency
            occ = Math.max(occ, (int) windowsize);
        }

        return occ; // Return maximum frequency
    }
}