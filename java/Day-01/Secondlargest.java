

public class Secondlargest {

    // {10,4,5,2,14,3} => ans = 10

    public static int secondlargest(int[] nums){
        int ans = 0;
        int max = 0;
        int n = nums.length;
        for(int i =0;i<n;i++){
            if(max < nums[i]){
                ans = max;
                max = nums[i];

            }
            else if(nums[i] > ans && nums[i] < max){
                ans = nums[i];
            }
        }

       
        return ans;
    } // Time Complexity -> O(n) Space Complexity -> O(1)

    public static void main(String[] args) {
        int[] nums = {12, 35, 1, 10, 34, 1};
        System.out.println(secondlargest(nums));
    }
    
}
