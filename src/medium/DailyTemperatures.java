package medium;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class DailyTemperatures {

    static void main() {
        int[] temperatures = new int[]{73, 74, 75, 71, 69, 72, 76, 73};

//        System.out.println(Arrays.toString(dailyTemperatures(temperatures)));

        temperatures = new int[]{89, 62, 70, 58, 47, 47, 46, 76, 100, 70};
        System.out.println(Arrays.toString(dailyTemperatures(temperatures)));
    }

    private static int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] result = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[stack.peekFirst()] < temperatures[i]) {
                result[stack.peekFirst()] = i - stack.peekFirst();
                stack.pop();
            }
            stack.push(i);
        }
        return result;
    }
}
