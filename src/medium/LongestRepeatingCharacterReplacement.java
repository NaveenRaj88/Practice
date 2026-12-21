package medium;

public class LongestRepeatingCharacterReplacement {


    static void main() {
//        System.out.println(characterReplacement("ABAB", 2));
        System.out.println(characterReplacement("AABABBA", 1));
    }

    public static int characterReplacement(String s, int k) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        if (s.length() <= k) {
            return s.length();
        }
        int[] charFrequency = new int[26];
        int longestWindow = 0;
        int maxFrequency = 0;
        for (int start = 0, i = 0; i < s.length(); i++) {
            charFrequency[s.charAt(i) - 'A']++;
            maxFrequency = Math.max(maxFrequency, charFrequency[s.charAt(i) - 'A']);
            if ((i-start+1) - maxFrequency <= k) {
                longestWindow = Math.max(longestWindow, i - start + 1);
            }else{
                charFrequency[s.charAt(start) - 'A']--;
                start = start+1;
            }

        }
        return longestWindow;
    }
}
