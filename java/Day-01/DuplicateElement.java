import java.util.HashMap;
import java.util.Map;

public class DuplicateElement {
    public static int duplicate(int[] nums){
        Map<Integer,Integer> mp = new HashMap<>();
        int ans = -1;
        for(int i =0;i<nums.length;i++){
            if(mp.containsKey(nums[i])){
                mp.put(nums[i],mp.get(nums[i])+1);
            }
            else{
                mp.put(nums[i], 1);
            }
        }

        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            if(entry.getValue() > 1){
                ans = entry.getKey();
            }
        }

        return ans;
    } // Time Complexity => O(n) + O(n) = O(2n) => O(n) Space Complexity => O(n)


    public static int duplicate_element_n(int[] nums){
        boolean[] iter = new boolean[nums.length+1];
        for(int  i =0;i<nums.length;i++){
            if(iter[nums[i]]){
                return nums[i];
            }
            iter[nums[i]] = true;
        }
        return -1;
    }


    public static void main(String[] args) {
        int[] nums = {3,1,3,4,2};
        // System.out.println(duplicate(nums));
        System.out.println(duplicate_element_n(nums));
    }
}
