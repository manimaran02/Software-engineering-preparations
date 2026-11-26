public class ReverseInteger{

    // num = 12345  => 54321 
    // 12345 % 10 => 5

    public static int reverseint(int num){
        int rev = 0;
        while(num !=0){
            int rem = num%10;
            rev = rev*10+rem;
            num = num/10;
        }

        return rev;
    }
    public static void main(String[] args) {
        int ans = reverseint(12345);
        System.out.println(ans);
    }
}