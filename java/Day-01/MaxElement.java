public class MaxElement {
    
    public static int maxElem(int[] nums){
        int max = 0;
        for(int i =0;i<nums.length;i++){
            if(max < nums[i]){
                max = nums[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {1,5,3,2,7,3};
        System.out.println(maxElem(arr));
    }
}
