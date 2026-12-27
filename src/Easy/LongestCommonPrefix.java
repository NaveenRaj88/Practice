package Easy;

public class LongestCommonPrefix {

    static void main() {
        String[] strs = {"flower", "flow", "flight"};
//        System.out.println(longestCommonPrefix(strs));
//        strs = new String[]{"dog", "racecar", "car"};
//        System.out.println(longestCommonPrefix(strs));

        strs = new String[]{"ab", "a"};
        System.out.println(longestCommonPrefix(strs));
    }

    public static String longestCommonPrefix(String[] strs) {
        int shortestStr = strs[0].length();
        for(String s: strs){
            shortestStr = Math.min(shortestStr, s.length());
        }
        int i =0;
        while(i< shortestStr){
            char c = strs[0].charAt(i);
            if(!isCharsMatches(strs, c, i)){
                break;
            }
            i++;
        }
        return strs[0].substring(0, i);
    }

    private static boolean isCharsMatches(String[] strs, char c, int position) {
        int j =1;
        while(j<strs.length){
            if(c != strs[j].charAt(position)){
                return false;
            }
            j++;
        }
        return true;
    }
}
