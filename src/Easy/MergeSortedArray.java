package Easy;

import java.util.Arrays;

public class MergeSortedArray {

    static void main() {
        int[] nums1 = new int[]{1,2,3,0,0,0};
        int[] nums2 = new int[]{2,5,6};
        merge(nums1,3, nums2,3);
        System.out.println(Arrays.toString(nums1));
        nums1 = new int[]{0, 0, 0};
        nums2 = new int[]{1,2,3};
        merge(nums1,0, nums2,3);
        System.out.println(Arrays.toString(nums1));

//        System.out.println(Arrays.toString(nums1));
    }

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = nums1.length-nums2.length-1;
        int p2 = nums2.length-1;

        for(int i = nums1.length-1; i>=0; i--){
            if (p2 < 0){
                break;
            }
            if(p1>=0 && nums1[p1] > nums2[p2]){
                nums1[i] = nums1[p1];
                p1--;
            }
            else{
                nums1[i] = nums2[p2];
                p2--;
            }
        }
    }

}
