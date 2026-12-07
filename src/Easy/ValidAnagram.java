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

        if(s == null || t== null || s.length() != t.length()){
            return false;
        }
        s = s.toLowerCase();
        t = t.toLowerCase();
        boolean validAnagram = true;
        Map<Character, Integer> indexMap = new HashMap<>();
        for(int i=0; i < s.length(); i++){
            indexMap.merge(s.charAt(i), 1, Integer::sum);
        }
        for( int i=0; i<t.length(); i++){
            int recurrence = indexMap.getOrDefault(t.charAt(i), 0);
            if(recurrence <= 0){
                validAnagram = false;
                break;
            }
            indexMap.put(t.charAt(i), indexMap.get(t.charAt(i))-1);
        }
        return validAnagram;
    }

}
