package Easy;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static void main(String[] args) {
        System.out.println(Arrays.toString(getTwoSum(new int[]{3,3}, 6)));
        System.out.println(Arrays.toString(getTwoSum(new int[]{3,4}, 6)));
    }

    public static int[] getTwoSum(int[] nums, int target){
        Map<Integer, Integer> indexMap = new HashMap<>();
        for(int start =0; start < nums.length; start++){
            int complement = target - nums[start];
            if(indexMap.containsKey(complement)){
                return new int[]{indexMap.get(complement), start};
            }
            indexMap.put( nums[start], start);
        }
            return null;
    }
}
