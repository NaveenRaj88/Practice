package Easy;

import java.util.Arrays;

public class ReverseString {

    static void main() {
        char[]  chars = new char[] {'h','e','l','l','o'};
        reverseString(chars);
        System.out.println(Arrays.toString(chars));
    }


    public static  void reverseString(char[] s) {
        if(s == null || s.length < 2){
            return;
        }

        int left = 0;
        int right = s.length-1;
        while(left <  right){
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
}
