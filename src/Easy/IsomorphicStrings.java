package Easy;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class IsomorphicStrings {
    public static void main(String[] args) {
        String s = "egg";
        String t = "add";
        System.out.println(isIsomorphic(s,t));
        System.out.println(isIsomorphic("foo","bar"));
    }

    public static boolean isIsomorphic(String s , String t){

        if(s.length() != t.length()){
            return false;
        }
        Map<Character, Character> sTot = new HashMap<>();
        Map<Character, Character> tTos = new HashMap<>();
        int i =0;
        while(i < s.length()){
            if(sTot.containsKey(s.charAt(i)) || tTos.containsKey(t.charAt(i))){
                if(Objects.equals(s.charAt(i), tTos.get(t.charAt(i))) && Objects.equals(t.charAt(i), sTot.get(s.charAt(i)) ) ) {

                } else {
                    return false;
                }
            }else if(!sTot.containsKey(s.charAt(i)) && !tTos.containsKey(t.charAt(i))){
                sTot.put(s.charAt(i), t.charAt(i));
                tTos.put(t.charAt(i), s.charAt(i));
            }
            i++;
        }
        return true;
    }
}
