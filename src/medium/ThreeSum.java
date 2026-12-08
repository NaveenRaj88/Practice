package medium;

import java.util.*;

public class ThreeSum {

    public static void main(String[] args) {
        ThreeSum threeSum = new ThreeSum();
        int[] nums = {-1, 0, 1, 2, -1, -4};
        threeSum2(nums);
//        int[] nums = {0,0,0,0};
//         nums = {-100, -70, -60, 110, 120, 130, 160};
//        System.out.println(threeSum.threeSum(nums));
    }

    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int a = 0, b = 1, c = nums.length - 1;
        Set<List<Integer>> threeSums = new HashSet<>();
        while (b < nums.length - 1) {
            while (b < c) {
                int sum = nums[a] + nums[b] + nums[c];
                if (sum == 0) {
                    Integer[] intArray = new Integer[]{nums[a], nums[b], nums[c]};
                    threeSums.add(Arrays.asList(intArray));
                    b++;
                    c--;
                } else if (sum < 0) {
                    b++;
                } else {
                    c--;
                }
            }
            a++;
            b = a + 1;
            c = nums.length - 1;
        }
        return new ArrayList<>(threeSums);
    }

    private static void threeSum2(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> result = new HashSet<>();
        int i = 0;
        while (i < nums.length - 2) {
            int j = i + 1;
            int k = nums.length - 1;
            if (nums[i] > 0) {
                break;
            }
            if (i > 0 && nums[i] == nums[i - 1]) {
                i++;
                continue;
            }
            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                if (sum < 0) {
                    j++;
                } else if (sum > 0) {
                    k--;
                } else {
                    result.add(List.of(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                   while (j < k && nums[j] == nums[j - 1]) {
                        j++;
                    }
                    while (j<k && nums[k] == nums[k + 1]) {
                        k--;
                    }
                }

            }

            i++;
        }
        System.out.println(result.toString());
    }
}
