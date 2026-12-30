package Easy;

public class IsSubsequence {

    static void main() {
        System.out.println(isSubsequence("abc","ahbgdc"));
    }

    public static boolean isSubsequence(String s, String t) {
        if(s == null || s.trim().length() == 0){
            return true;
        }
        int spointer = 0;
        for(int i = 0; i< t.length() && spointer < s.length(); i++){
            if(s.charAt(spointer) == t.charAt(i)){
                spointer++;
            }
        }

        return spointer == s.length();
    }
}
