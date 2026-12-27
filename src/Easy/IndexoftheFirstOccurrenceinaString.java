package Easy;

public class IndexoftheFirstOccurrenceinaString {

    static void main() {
        System.out.println(strStr("sadbutsad", "sad"));
        System.out.println(strStr("leetcode", "leeto"));
        System.out.println(strStr("hello", "ll"));
        System.out.println(strStr("abc", "c"));
    }


    public static int strStr(String haystack, String needle) {
        if(needle == null || needle.length() ==0){
            return -1;
        }
        if(haystack.equals(needle)){
            return 0;
        }
        int maxIter = haystack.length() - needle.length();
        for(int i=0; i <= maxIter; i++){
            if(haystack.charAt(i) == needle.charAt(0) && haystack.substring(i, i+needle.length()).equals(needle)){
                return i;
            }
        }
        return -1;
    }
}
