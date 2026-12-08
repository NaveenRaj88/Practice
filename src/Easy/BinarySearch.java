package Easy;

public class BinarySearch {

    static void main() {
        int[] nums = new int[]{-1,0,3,5,9,12};
        System.out.println(binarySearchIndex(nums, 9));
    }

    private static int binarySearchIndex(int[] nums, int target){
        int left=0, right = nums.length-1;
        ;
        while(left <= right){
            int mid =  + left + (right - left )/2;
            if(nums[mid] == target){
                return mid;
            }else if(nums[mid] < target){
                left = mid+1;
            }else {
                right = mid - 1;
            }

        }
        return -1;
    }

}

