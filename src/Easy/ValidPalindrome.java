package Easy;

import java.util.Objects;

public class ValidPalindrome {

    static void main() {
//        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println(isPalindrome(".,"));
    }

    public static boolean isPalindrome(String s) {
        if(s == null || s.length() ==0 || s.trim().length() ==0){
            return true;
        }

        int l = 0;
        int r = s.length()-1;
        while(l<r){
            while(l < s.length() && !Character.isLetterOrDigit(s.charAt(l))){
                l++;
            }
            while(r >= 0 && !Character.isLetterOrDigit(s.charAt(r))){
                r--;
            }
            if(l>=r){
                return true;
            }
            if(!Objects.equals(Character.toLowerCase(s.charAt(l)), Character.toLowerCase(s.charAt(r)))){
                return false;
            }
            r--;
            l++;
        }
        return true;
    }
}
