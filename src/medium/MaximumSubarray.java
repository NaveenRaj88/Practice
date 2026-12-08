package medium;

public class MaximumSubarray {

    static void main() {
        int[] ar = new int[]{-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(maxSubArray(ar));
        ar = new int[]{1};
        System.out.println(maxSubArray(ar));
        ar = new int[]{5,4,-1,7,8};
        System.out.println(maxSubArray(ar));
    }

    public static int maxSubArray(int[] nums) {
        int i = 0;
        int currentSum = nums[i];
        int maxSum = nums[i];
        i++;
        while (i < nums.length) {
            currentSum = Math.max(nums[i], nums[i] + currentSum);
            maxSum = Math.max(maxSum, currentSum);
            i++;
        }
        return maxSum;
    }
}
