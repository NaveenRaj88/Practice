package Easy;

public class ReverseWordsinaStringIII {

    static void main() {
        System.out.println(reverseWords("Let's take LeetCode contest"));
        System.out.println(reverseWords("Mr Ding"));
    }

    public static String reverseWords(String s) {
        if(s == null || s.trim().length() ==0){
            return s;
        }
        char[] schar = s.toCharArray();
        int start =0;
        for(int i=0; i< schar.length; i++){
            if(schar[i] == ' '|| i == schar.length-1){

                reverseCharRange(schar, start,i);
                start = i+1;
            }
        }
       return String.valueOf(schar);
    }

    private static void reverseCharRange(char[] schar, int start, int end){
        if(schar[end] ==' '){
            end--;
        }
        while(start< end){
            char temp = schar[start];
            schar[start] = schar[end];
            schar[end] = temp;
            start++;
            end --;
        }
    }
}
