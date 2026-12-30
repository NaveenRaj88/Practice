package Easy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class IntersectionofTwoArrays {

    static void main() {
        int[] nums1 = {1,2,2,1};
        int[] nums2 = {2,2};
        System.out.println(Arrays.toString(intersection(nums1, nums2)));

        nums1 = new int[]{4,9,5};
        nums2 = new int[]{9,4,9,8,4};

        System.out.println(Arrays.toString(intersection(nums1, nums2)));
    }

    public static int[] intersection(int[] nums1, int[] nums2) {
        int[] longestArray = nums1;
        int[] shortestArray = nums2;
        if(nums2.length > nums1.length){
            longestArray = nums2;
            shortestArray = nums1;
        }
        Set<Integer> referenceSet = new HashSet<>();
        for(int i: longestArray){
            referenceSet.add(i);
        }
        ArrayList<Integer> intersection = new ArrayList<>();
        for(int i : shortestArray){
            if(referenceSet.contains(i)){
                intersection.add(i);
                referenceSet.remove(i);
            }
        }
        return intersection.stream().mapToInt(Integer::intValue).toArray();
    }
}
