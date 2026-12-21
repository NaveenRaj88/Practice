package Easy;

public class MaximumAverageSubarrayI {


    static void main() {
        int[] nums = {1, 12, -5, -6, 50, 3};
//        System.out.println(findMaxAverage(nums, 4));
        nums = new int[]{-1};
        System.out.println(findMaxAverage(nums, 1));
    }

    public static double findMaxAverage(int[] nums, int k) {
        double maxAverage = Double.NEGATIVE_INFINITY;
        int maxSum =  Integer.MIN_VALUE;
        for (int start = 0, i = 0; i < nums.length; i++) {
            if (i-start+1 > k){
                currentWindowSum -= nums[start];
                start = start +1;
            }
            currentWindowSum += nums[i];
            if(i-start+1 ==k) {
                maxAverage = Math.max(maxAverage, (double) currentWindowSum / (i - start + 1));
            }
        }
        return maxAverage;
    }
}
