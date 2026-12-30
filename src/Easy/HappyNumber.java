package Easy;

import java.util.HashSet;
import java.util.Set;

public class HappyNumber {
    public static void main(String[] args) {
        int n = 7;
//        System.out.println(isHappy(n));
        System.out.println(isHappy(19));

//        System.out.println(100%10);
    }

    public static boolean isHappy(int n){
       if(n ==0){
           return false;
       }
       Set<Integer> visitedNumber = new HashSet<>();
       while(!visitedNumber.contains(n)){
           if(n == 1){
               return true;
           }
           visitedNumber.add(n);
           int squareNumber = 0;
           while(n>0){
               int reminder = n%10;
               squareNumber += (reminder * reminder);
               n =  n/10;
           }
        n = squareNumber;
       }
       return false;
    }
}
