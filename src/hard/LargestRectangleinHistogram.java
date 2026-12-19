package hard;

import java.util.ArrayDeque;
import java.util.Deque;

public class LargestRectangleinHistogram {
    static void main() {
        int[] heights = new int[]{2,1,5,6,2,3};
        System.out.println(largestRectangleArea(heights));
    }

    public static int largestRectangleArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int largestRetangleArea = Integer.MIN_VALUE;
        for (int i = 0; i < heights.length; i++) {
            while(!stack.isEmpty() && heights[i] < heights[stack.peekFirst()]){
                int topIndex = stack.pop();
                int previousSmallIndex = stack.isEmpty() ? -1: stack.peek();
                int width = i - previousSmallIndex - 1;
                int area = heights[topIndex] * width;
                largestRetangleArea = Math.max(largestRetangleArea, area);
            }
            stack.push(i);
        }
        while(!stack.isEmpty()){
            int topIndex = stack.pop();
            int previousSmallIndex = stack.isEmpty() ? -1: stack.peek();
            int width = heights.length - previousSmallIndex - 1;
            int area = heights[topIndex] * width;
            largestRetangleArea = Math.max(largestRetangleArea, area);
        }
        return largestRetangleArea;
    }
}
