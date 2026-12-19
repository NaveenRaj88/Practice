package medium;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class KClosestPointstoOrigin {

    static void main() {
        int[][] input = new int[][]{{1, 3}, {-2, 2}};
        int[][] result = kClosest(input, 2);
        Arrays.stream(result).forEach(e -> {
            System.out.println(Arrays.toString(e));
        });
    }

    record PointDistance(int[] point, long distance) {

    }

    private static int[][] kClosest(int[][] points, int k) {
        PriorityQueue<PointDistance> maxHeap = new PriorityQueue<>(Comparator.comparingLong((PointDistance p) -> p.distance).reversed());
        for (int[] point : points) {
            long distance = 0;//Math.powExact((0 - point[0]), 2) + Math.powExact((0 - point[1]), 2);
            if (maxHeap.size() < k) {
                PointDistance p = new PointDistance(point, distance);
                maxHeap.add(p);
            } else if (maxHeap.peek().distance > distance) {
                maxHeap.poll();
                PointDistance p = new PointDistance(point, distance);
                maxHeap.add(p);
            }
        }

        return maxHeap.stream().map(p -> p.point).toArray(int[][]::new);
    }
}
