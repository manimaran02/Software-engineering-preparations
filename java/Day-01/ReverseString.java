public class ReverseString {
    public static String reverse_string(String s){
        StringBuilder rev = new StringBuilder();
        for(int i = s.length()-1;i>=0;i--){
           rev = rev.append(s.charAt(i));
        }
        return rev.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverse_string("mani"));
    }
}
