// 35. Search Insert Position

// Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

// You must write an algorithm with O(log n) runtime complexity.

 

// Example 1:

// Input: nums = [1,3,5,6], target = 5
// Output: 2
// Example 2:

// Input: nums = [1,3,5,6], target = 2
// Output: 1
// Example 3:

// Input: nums = [1,3,5,6], target = 7
// Output: 4
 

// Constraints:

// 1 <= nums.length <= 104
// -104 <= nums[i] <= 104
// nums contains distinct values sorted in ascending order.
// -104 <= target <= 104

public class SearchInsertPosition {
    
    public static int searchInsert(int[] nums,int target){
        
        int n = nums.length;
        int low = 0;
        int high = n-1;
        while(low <= high){
            int mid = low+(high-low)/2; // to prevent integer overflow.
            if(nums[mid]== target){
                return mid;
            }
            else if(target < nums[mid]){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }

        return low; // If the target is not found, return the index where it would be inserted.
    }

    public static void main(String[] args) {

        int[] nums = {1, 3, 5, 6};
        int target = 5;
        int result = searchInsert(nums, target);
        System.out.println(result); // Output: 2

        target = 2;
        result = searchInsert(nums, target);
        System.out.println(result); // Output: 1

        target = 7;
        result = searchInsert(nums, target);
        System.out.println(result); // Output: 4

    }
    
}
