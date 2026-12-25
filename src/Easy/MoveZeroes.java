package Easy;

import java.util.Arrays;

public class MoveZeroes {

    static void main() {
        moveZeroes(new int[] {0,1,0,3,12});
        moveZeroes(new int[] {0});
        moveZeroes(new int[] {0,0,0});
        moveZeroes(new int[] {1,0,1});

    }

    public static void moveZeroes(int[] nums) {
        if(nums == null || nums.length ==0){
            return;
        }
        for(int start =0, i=0; i< nums.length; i++){
                if(nums[i] != 0){
                    if(start != i){
                        int temp = nums[start];
                        nums[start] = nums[i];
                        nums[i] = temp;
                    }
                    start++;
                }
        }
        System.out.println(Arrays.toString(nums));

    }
}
