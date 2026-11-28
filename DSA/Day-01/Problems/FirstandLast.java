// 34. Find First and Last Position of Element in Sorted Array

// Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target value.

// If target is not found in the array, return [-1, -1].

// You must write an algorithm with O(log n) runtime complexity.

 

// Example 1:

// Input: nums = [5,7,7,8,8,10], target = 8
// Output: [3,4]
// Example 2:

// Input: nums = [5,7,7,8,8,10], target = 6
// Output: [-1,-1]
// Example 3:

// Input: nums = [], target = 0
// Output: [-1,-1]
 

// Constraints:

// 0 <= nums.length <= 105
// -109 <= nums[i] <= 109
// nums is a non-decreasing array.
// -109 <= target <= 109


public class FirstandLast {

    public static int findFirst(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int first = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2; // to prevent integer overflow.
            if (nums[mid] == target) {
                first = mid;
                high = mid - 1; // Continue searching in the left half.
            } else if (target < nums[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
            
        }

        return first;
    }
        public static int findLast(int[] nums, int target) {
            int low = 0;
            int high = nums.length - 1;
            int last = -1;

            while (low <= high) {
                int mid = low + (high - low) / 2; // to prevent integer overflow.
                if (nums[mid] == target) {
                    last = mid;
                    low = mid + 1; // Continue searching in the right half.
                } else if (target < nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

        return last;
    }

    public static int[] searchRange(int[] nums, int target) {
        int[] result = new int[2];
        result[0] = findFirst(nums, target);
        result[1] = findLast(nums, target);
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;
        int[] result = searchRange(nums, target);
        System.out.println("[" + result[0] + ", " + result[1] + "]"); // Output: [3, 4]

        target = 6;
        result = searchRange(nums, target);
        System.out.println("[" + result[0] + ", " + result[1] + "]"); // Output: [-1, -1]

        nums = new int[]{};
        target = 0;
        result = searchRange(nums, target);
        System.out.println("[" + result[0] + ", " + result[1] + "]"); // Output: [-1, -1]
    }
}
