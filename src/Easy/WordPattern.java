package Easy;

import java.util.HashMap;
import java.util.Map;

public class WordPattern {

    static void main() {
        System.out.println(wordPattern("abba", "dog cat cat dog"));
        System.out.println(wordPattern("abba", "dog cat cat fish"));
        System.out.println(wordPattern("aaaa", "dog cat cat dog"));

    }

    public static boolean wordPattern(String pattern, String s) {
        if(s== null || pattern == null || s.trim().length() == 0){
            return false;
        }
        String[] sWords = s.trim().split(" ");
        if(pattern.length() != sWords.length){
            return false;
        }

        Map<Character, String> pTos = new HashMap<>();
        Map<String,Character>  sTop = new HashMap<>();

        for (int i =0; i < pattern.length(); i++){
            if(pTos.containsKey(pattern.charAt(i)) || sTop.containsKey(sWords[i])){
                if(!(sWords[i].equals(pTos.get(pattern.charAt(i))) && pattern.charAt(i) == sTop.get(sWords[i]))){
                    return false;
                }
            }else{
                sTop.put(sWords[i], pattern.charAt(i));
                pTos.put(pattern.charAt(i), sWords[i]);
            }

        }
        return true;
    }
}
