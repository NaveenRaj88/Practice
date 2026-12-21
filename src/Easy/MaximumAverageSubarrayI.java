package Easy;

public class MaximumAverageSubarrayI {


    static void main() {
        int[] nums = {1, 12, -5, -6, 50, 3};
//        System.out.println(findMaxAverage(nums, 4));
        nums = new int[]{-1};
        System.out.println(findMaxAverage(nums, 1));
    }

    public static double findMaxAverage(int[] nums, int k) {
        int maxSum =  Integer.MIN_VALUE;
        int currentSum = 0;
        for (int start = 0, i = 0; i < nums.length; i++) {
            if (i-start+1 <= k){
                currentSum = currentSum + nums[i];
            }else{
                currentSum -= currentSum - nums[start];
                start++;
                currentSum = currentSum + nums[i];
            }
            if(i-start+1 == k) {
                maxSum = Math.max(currentSum, maxSum);
            }
        }
        return maxSum/k;
    }
}
