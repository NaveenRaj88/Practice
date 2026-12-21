package medium;

import java.sql.Array;
import java.util.*;

public class FindAllAnagramsinaString {

    static void main() {
        System.out.println(findAnagrams("cbaebabacd", "abc"));
    }

    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> anangramsIndexList = new ArrayList<>();
        if(p.length() > s.length()){
            return anangramsIndexList;
        }
        Map<Character, Integer> pMap = new HashMap<>();
        Map<Character, Integer> sMap = new HashMap<>();
        int index = 0;
        while(index < p.length()){
            pMap.merge(p.charAt(index), 1, Integer::sum );
            sMap.merge(s.charAt(index), 1, Integer::sum );
            index++;
        }

        for(int start =0, i = start+ p.length()-1; i  < s.length(); start++, i++){
            if(checkifMapsAreSame(pMap, sMap)){
                anangramsIndexList.add(start);
            }
            if(sMap.containsKey(s.charAt(start)) && sMap.get(s.charAt(start)) >1){
                sMap.put(s.charAt(start), sMap.get(s.charAt(start))-1);
            }else {
                sMap.remove(s.charAt(start));
            }

            if(i+1 < s.length()){
                sMap.merge(s.charAt(i+1), 1, Integer::sum);
            }
        }
        return anangramsIndexList;
    }

    private static boolean checkifMapsAreSame(Map<Character, Integer> pMap, Map<Character, Integer> sMap){
        if(pMap.size() != sMap.size()){
            return false;
        }
        for(Character ch : pMap.keySet()){
            if(!Objects.equals(pMap.get(ch), sMap.get(ch))){
                return false;
            }
        }

        return true;
    }
}
