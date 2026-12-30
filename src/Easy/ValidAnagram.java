package Easy;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {

    public static void main(String[] args) {
        String s = "liril";
        String t = "rilli";
        System.out.println(isAnagram(s, t));
    }

    public static boolean isAnagram(String s, String t) {

        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> sMap = new HashMap<>();
        for(char c: s.toCharArray()){
            sMap.merge(c, 1, Integer::sum);
        }
        boolean isanagram = true;
        for(char c: t.toCharArray()){
            if(!sMap.containsKey(c)){
                isanagram =false;
                break;
            }
            if(sMap.get(c) == 1){
                sMap.remove(c);
            }else{
                sMap.put(c, sMap.get(c)-1);
            }

        }
        return isanagram;
    }

}
