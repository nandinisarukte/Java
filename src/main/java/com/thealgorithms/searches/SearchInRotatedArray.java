package com.thealgorithms.searches;

/**
 * Searches for a target value in a rotated sorted array using binary search.
 *
 * <p>Time Complexity: O(log n)
 * <p>Space Complexity: O(1)
 */
public class SearchInRotatedArray {

    /**
     * Searches for the target in the given rotated sorted array.
     *
     * @param nums the rotated sorted array
     * @param target the value to search for
     * @return the index of the target if found, otherwise -1
     */
    public static int search(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return -1;
        }

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // Left half is sorted
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            // Right half is sorted
            else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}