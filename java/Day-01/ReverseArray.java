public class ReverseArray {
    
    // [1,2,3,4,5] => [5,4,3,2,1]

    public void reverse(int[] arr){
        int i =0;
        int j = arr.length-1;
        while(i<j){
            int temp = arr[i];
            arr[i]= arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        ReverseArray obj = new ReverseArray();
        int[] arr = {1,2,3,4,5};
        obj.reverse(arr);

        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }   
    }
}
