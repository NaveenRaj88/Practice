package Easy;

import java.util.Arrays;

public class TwoSumIIInputArrayIsSorted {

    static void main() {
        System.out.println(Arrays.toString(twoSum(new int[]{2,7,11,15}, 9)));
    }

    public static int[] twoSum(int[] numbers, int target) {
        int left =0;
        int right =numbers.length-1;
        int[] sumArray = new int[2];
        while(left < right){
            int sum = numbers[left] + numbers[right];
            if(sum == target){
                sumArray[0] = left+1;
                sumArray[1] = right+1;
                break;
            }
            else if(sum < target){
                left++;
            }else {
                right--;
            }
        }
        return sumArray;
    }
}
