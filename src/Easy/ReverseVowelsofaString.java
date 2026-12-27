package Easy;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ReverseVowelsofaString {

    static void main() {
        System.out.println(reverseVowels("IceCreAm"));
        System.out.println(reverseVowels("leetcode"));


    }

    public static String reverseVowels(String s) {
        if (s == null || s.trim().length() == 0) {
            return s;
        }

        Set<Character> vowelSet = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));
        int i = s.length() - 1;
        int start = 0;
        char[] charArray = s.toCharArray();
        while (i >= start) {
            if (vowelSet.contains(charArray[start]) && vowelSet.contains(charArray[i])) {
                char temp = charArray[start];
                charArray[start] = charArray[i];
                charArray[i] = temp;
                start++;
                i--;
            }
            while (start <= i && !vowelSet.contains(charArray[start])) {
                start++;
            }
            while (i >= start && !vowelSet.contains(charArray[i])) {
                i--;
            }
        }
        return String.valueOf(charArray);
    }
}
