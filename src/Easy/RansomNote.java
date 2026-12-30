package Easy;

import java.util.HashMap;
import java.util.Map;

public class RansomNote {

    static void main() {
        System.out.println(canConstruct("a", "b"));
        System.out.println(canConstruct("aa", "ab"));
        System.out.println(canConstruct("aa", "aab"));

        System.out.println(canConstruct("bg", "efjbdfbdgfjhhaiigfhbaejahgfbbgbjagbddfgdiaigdadhcfcj"));
    }

    public static boolean canConstruct(String ransomNote, String magazine) {
        if(magazine == null || magazine.trim().length() ==0){
            return false;
        }
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for(char c: ransomNote.toCharArray()){
            frequencyMap.merge(c, 1, Integer::sum);
        }
        for (char c: magazine.toCharArray()){
            if(frequencyMap.isEmpty()){
                return true;
            }else if(frequencyMap.containsKey(c)){
                frequencyMap.computeIfPresent(c, (key, value) -> value > 1 ? value-1 : null);
            }
        }
        return frequencyMap.isEmpty();
    }


}
