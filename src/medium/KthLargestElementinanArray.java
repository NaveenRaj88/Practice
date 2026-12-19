package medium;

import java.util.Comparator;
import java.util.PriorityQueue;

public class KthLargestElementinanArray {

    static void main() {
        int[] nums = new int[]{3,2,1,5,6,4};
        int k = 2;
        System.out.println(findKthLargest(nums, k));
    }

    private static int findKthLargest(int[] nums, int k){
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(Comparator.comparingInt(i -> i));
        for (int i : nums){
            if(minHeap.size() < k){
                minHeap.add(i);
            }else if(minHeap.peek() < i) {
                minHeap.poll();
                minHeap.add(i);
            }
        }
        return minHeap.peek();
    }
}
