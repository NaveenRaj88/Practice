package medium;

public class MinimumSizeSubarraySum {

    static void main() {
        int[] nums = {2,3,1,2,4,3};
//        System.out.println(minSubArrayLen(7, nums));
//        nums = new int[]{1, 1, 1, 1, 1, 1, 1, 1};
//        System.out.println(minSubArrayLen(8, nums));
        nums = new int[]{5,1,3,5,10,7,4,9,2,8};
        System.out.println(minSubArrayLen(15, nums));
        nums = new int[]{7,1,1};
        System.out.println(minSubArrayLen(7, nums));
    }

    public static  int minSubArrayLen(int target, int[] nums) {
        if(target ==0 || nums == null || nums .length == 0){
            return 0;
        }
        int currentSum =0;
        int minimumWindowSize = 0;

        for(int start =0, i =0; i < nums.length; i++){
            currentSum += nums[i];
            while(currentSum-nums[start] >= target){
                currentSum -= nums[start];
                start = start+1;


            }
            if(currentSum >= target){
  if(minimumWindowSize ==0){
                    minimumWindowSize = i-start +1;
                }else {
                    minimumWindowSize = Math.min(i - start + 1, minimumWindowSize);
                }
            }
        }
        return minimumWindowSize;
    }


}
