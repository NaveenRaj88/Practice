package Easy;

import java.util.HashMap;
import java.util.Map;

public class LengthOfLongestSubstring {

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abba"));
        System.out.println(lengthOfLongestSubstring("abcabcbb"));
        System.out.println(lengthOfLongestSubstring("bbbbb"));
        System.out.println(lengthOfLongestSubstring("pwwkew"));
        System.out.println(lengthOfLongestSubstring(""));
    }

    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        if (s.length() == 1) {
            return 1;
        }

        Map<Character, Integer> indexMap = new HashMap<>();
        int maxSubStringLength = 0;

        for(int start =0, i = 0; i< s.length(); i++){
            if(indexMap.containsKey(s.charAt(i)) && indexMap.get((char)s.charAt(i)) >= start ){
                start = indexMap.get(s.charAt(i))+1;
            }
            indexMap.put(s.charAt(i), i);
            maxSubStringLength = Math.max(maxSubStringLength, (i+1)-start);
        }


        return maxSubStringLength;
    }
}
