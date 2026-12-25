package Easy;

import java.util.Arrays;

public class RemoveDuplicatesfromSortedArray {

    static void main() {
        int[] nums = new int[] {1,1,2};
        System.out.println(removeDuplicates(nums) +"arrays"+ Arrays.toString(nums));
        nums = new int[]{0,0,1,1,1,2,2,3,3,4};
        System.out.println(removeDuplicates(nums) +"arrays"+ Arrays.toString(nums));
    }

    public static int removeDuplicates(int[] nums) {
        if (nums == null || nums.length <= 0) {
            return 0;
        }
        int start =0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[start] != nums[i]) {
                nums[start+1] = nums[i];
                start++;
            }
        }
        return start+1;
    }
}
