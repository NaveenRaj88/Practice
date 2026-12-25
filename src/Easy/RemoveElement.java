package Easy;

import java.util.Arrays;

public class RemoveElement {

    static void main() {

        int[] nums = {3,2,2,3};
//        System.out.println(removeElement(nums,3) + " "+ Arrays.toString(nums));
        nums = new int[] {0,1,2,2,3,0,4,2};
        System.out.println(removeElement(nums,2) + " "+ Arrays.toString(nums));
    }

    public static int removeElement(int[] nums, int val) {
        if (nums == null || nums.length== 0) {
            return 0;
        }
        int start = 0;
        for (int i = 0; i < nums.length; i++) {
              if(nums[start] == val && nums[i] != val){
                nums[start] = nums[i];
                start ++;
            }else if (nums[start] != val && nums[i] == val){
                start = i;
            }
        }
        return start;
    }

}


