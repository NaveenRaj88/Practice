package Easy;

public class MergeStringsAlternately {

    static void main() {
        System.out.println(mergeAlternately("abc", "pqr"));
        System.out.println(mergeAlternately("ab", "pqrs"));
        System.out.println(mergeAlternately("abcd", "pq"));

    }

    public static String mergeAlternately(String word1, String word2) {
        int length = word1.length() +word2.length() - 1;
        int w1Pointer= 0;
        int w2Pointer=0;
        int current =0;
        StringBuilder str = new StringBuilder();
        while(current <= length){
            if(w1Pointer < word1.length() && w2Pointer< word2.length()){
                str.append(word1.charAt(w1Pointer++)).append(word2.charAt(w2Pointer++));
                current+=2;
            }else if(w1Pointer >= word1.length()){
                str.append(word2.charAt(w2Pointer++));
                current++;
            }else {
                str.append(word1.charAt(w1Pointer++));
                current++;
            }
        }
        return str.toString();
    }

}
