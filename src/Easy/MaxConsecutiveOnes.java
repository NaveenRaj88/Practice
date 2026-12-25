package Easy;

import java.util.Spliterator;

public class MaxConsecutiveOnes {

    static void main() {
        System.out.println(findMaxConsecutiveOnes(new int[]{1,1,0,1,1,1}));
        System.out.println(findMaxConsecutiveOnes(new int[]{0}));
        System.out.println(findMaxConsecutiveOnes(new int[]{0,0}));
        System.out.println(findMaxConsecutiveOnes(new int[]{1,1,0,1,1,1}));
    }

    public static int findMaxConsecutiveOnes(int[] nums) {
        if(nums == null || nums.length ==0){
            return 0;
        }
        int maxSubArrayLength = 0;

        for(int start =0, i=0; i < nums.length; i++){
            if(i< nums.length && nums[i] != 1){
                start=i+1;
            }
            maxSubArrayLength = Math.max(i-start+1, maxSubArrayLength);
        }
        return maxSubArrayLength;
    }
}
