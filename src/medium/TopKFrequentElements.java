package medium;

import java.util.*;

public class TopKFrequentElements {

     void main() {
        int[] nums = new int[]{1,1,1,2,2,3};
        System.out.println(Arrays.toString(getTopkElements(nums, 2)));
    }

    private static int[] getTopkElements(int[] nums, int k){
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a.getValue()));
        HashMap<Integer, Integer> frequencyCounter = new HashMap<>();
        Arrays.stream(nums).forEach(e -> frequencyCounter.merge(e, 1, Integer::sum));
        frequencyCounter.entrySet().forEach(entry -> {
            if(minHeap.size()< k ){
                minHeap.add(entry);
            }
            else if (minHeap.peek().getValue() < entry.getValue()){
                minHeap.poll();
                minHeap.add(entry);
            }
        });
        return  minHeap.stream().mapToInt(entry -> entry.getKey()).toArray();
    }

}
