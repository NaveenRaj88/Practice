package medium;

public class MaxConsecutiveOnesIII {

    static void main() {
        int[] nums = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        System.out.println(longestOnes(nums, 2));
        nums = new int[] {0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
        System.out.println(longestOnes(nums, 3));
    }

    public static int longestOnes(int[] nums, int k) {
        int maxOneSubarraySize = 0;
        int currentFlips = 0;
        for (int start = 0, i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                currentFlips++;
            }

            while (currentFlips > k) {
                if(nums[start] ==0){
                    currentFlips --;
                }
                start = start+1;
            }
            maxOneSubarraySize = Math.max(maxOneSubarraySize, i - start + 1);
        }
        return maxOneSubarraySize;
    }

}
