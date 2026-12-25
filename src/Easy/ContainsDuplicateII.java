package Easy;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicateII {

    static void main() {
//        System.out.println(containsNearbyDuplicate(new int[]{1, 2, 3, 1}, 3));
//        System.out.println(containsNearbyDuplicate(new int[]{1,0,1,1}, 1));
//        System.out.println(containsNearbyDuplicate(new int[]{1,2,3,4,5,6,7,8,9,9}, 3));
        System.out.println(containsNearbyDuplicateOptimised(new int[]{1, 2, 3, 1, 2, 3}, 2));

    }

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        for (int start = 0; start < nums.length - 1; start++) {
            int i = start + 1;
            while (i < nums.length && i - start <= k) {
                if (checkForMatches(start, i, nums, k)) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    private static boolean checkForMatches(int i, int j, int[] nums, int k) {
        return (nums[i] == nums[j] && Math.abs(i - j) <= k);

    }


    public static boolean containsNearbyDuplicateOptimised(int[] nums, int k) {

        if (k <= 0 || nums == null || nums.length < 2) {
            return false;
        }
        Set<Integer> windowIntegers = new HashSet<>();

        for (int start = 0, i = 0; i < nums.length; i++) {
            if (i - start > k) {
                windowIntegers.remove(nums[start]);
                start ++;
            }
            if (windowIntegers.contains(nums[i])) {
                return true;
            }
            windowIntegers.add(nums[i]);
        }
        return false;
    }
}
