package Easy;

import java.util.Arrays;

public class SquaresofaSortedArray {

    static void main() {
        int[] nums = new int[] {-4,-1,0,3,10};
        System.out.println(Arrays.toString(sortedSquares(nums)));
    }

    public static int[] sortedSquares(int[] nums) {
        int[] result = new int[nums.length];
        int start =0;
        int i= nums.length-1;
        int pointer = nums.length -1;
        while(start <= i){
            if(Math.abs(nums[start]) >= Math.abs(nums[i])){
                result[pointer] = nums[start] * nums[start];
                start++;
            }else{
                result[pointer] = nums[i] * nums[i];
                i--;
            }
                pointer--;
        }

        return result;
    }
}
