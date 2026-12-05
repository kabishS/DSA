package String;

public class Reverse_a_string {
    public static void main(String[] args) {
        String s = "hello";
        String ans = "";
        for(int i=s.length()-1; i>=0; i--){
            char c = s.charAt(i);
            ans += c;
        }
        System.out.println(ans);
    }
}
