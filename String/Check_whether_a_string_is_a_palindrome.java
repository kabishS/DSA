package String;

public class Check_whether_a_string_is_a_palindrome {
    public static void main(String[] args) {
        String s = "mom";
        String ans = "";
        for(int i=s.length()-1; i>=0; i--){
             char c = s.charAt(i);
             ans += c;
        }

        if (s.equals(ans)){
            System.out.println("palindrom");
        }
        else{
            System.out.println("not palindrom");
        }
    }   
}
