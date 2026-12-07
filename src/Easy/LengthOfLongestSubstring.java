package Easy;

import java.util.HashMap;
import java.util.Map;

public class LengthOfLongestSubstring {

public static void main(String[] args){
    System.out.println(lengthOfLongestSubstring("abba"));
    System.out.println(lengthOfLongestSubstring("abcabcbb"));
    System.out.println(lengthOfLongestSubstring("bbbbb"));
    System.out.println(lengthOfLongestSubstring("pwwkew"));
    System.out.println(lengthOfLongestSubstring(""));
}

    public static int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        Map<Character, Integer> indexMap = new HashMap<>();
        int start = 0, end = 0;
        int currentLength = 0;
        for (start = 0; end < s.length();end++ ) {
            char c = s.charAt(end);
            if (indexMap.containsKey(c)) {
                int index  = indexMap.get(c);
                start = Math.max(index+1, start);
                indexMap.put(c, end);

            } else {

                indexMap.put(c, end);
            }
            maxLength = Math.max(maxLength, (end-start)+1);
        }
        return maxLength;
        // Implementation for finding the length of the longest substring without repeating characters

    }
}
