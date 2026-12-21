package medium;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class PermutationInString {

    static void main() {
//        System.out.println(checkInclusion("ab", "eidbaooo"));
//        System.out.println(checkInclusion("ab", "eidboaoo"));
        System.out.println(checkInclusion("adc", "dcda"));
    }

    public static boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()){
            return false;
        }
        Map<Character, Integer> s1Map = new HashMap<>();

        Map<Character, Integer> s2Map = new HashMap<>();
        int index = 0;
        while (index < s1.length()) {
            s1Map.merge(s1.charAt(index), 1, Integer::sum);
            s2Map.merge(s2.charAt(index), 1, Integer::sum);
            index++;
        }
        for (int start = 0; start <= s2.length() - s1.length(); start++) {
            if (s1Map.size() == s2Map.size()) {
                boolean isMatch = true;
                for (Character ch : s1Map.keySet()) {
                    if (s2Map.containsKey(ch) && Objects.equals(s1Map.get(ch), s2Map.get(ch))) {
                        continue;
                    } else {
                        isMatch = false;
                        break;
                    }
                }
                if (isMatch) {
                    return true;
                }
            }
            // remove the element from map and progress next slide of window
            s2Map.computeIfPresent(s2.charAt(start), (key, count) -> count > 1 ? count - 1 : null);
            if(start+s1.length() < s2.length()) {
                s2Map.merge(s2.charAt(start + s1.length()), 1, Integer::sum);
            }
        }
        return false;
    }
}
