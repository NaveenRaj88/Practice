package medium;

public class MaxConsecutiveOnesIII {

    static void main() {

    }

    public int longestOnes(int[] nums, int k) {
        int maxOneSubarraySize = 0;
        int currentFlips= 0;
        int indexOfFirstZeroInWindow =-1;
        for(int start=0, i=0; i< nums.length; i++){
            if(nums[i] == 0 && indexOfFirstZeroInWindow < 0){
                indexOfFirstZeroInWindow = i;
            }

            while(currentFlips > k){
                start = indexOfFirstZeroInWindow +1;
            }
            maxOneSubarraySize = Math.max(maxOneSubarraySize, i-start+1);
        }
        return maxOneSubarraySize;
    }

}
