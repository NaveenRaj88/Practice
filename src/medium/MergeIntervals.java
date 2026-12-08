package medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class MergeIntervals {
    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        ArrayList<int[]> mergedIntervals = merge(intervals);
        mergedIntervals.forEach( a ->
         System.out.println(Arrays.toString(a)));
        }


        public static ArrayList<int[]> merge(int[][] intervals){
            ArrayList<int[]> mergedIntervals = new ArrayList<>();
        if(intervals == null || intervals.length ==0){
            return mergedIntervals;
        }
           Arrays.sort(intervals, Comparator.comparing(a -> a[0]));
           int i =0;
            mergedIntervals.add(intervals[i]);
            i++;
           while(i< intervals.length){
               int[] interval = mergedIntervals.getLast();
                   int[] nextInterval = intervals[i];
                   if(interval[1] >= nextInterval[0]){
                       interval[1] = Math.max(interval[1], nextInterval[1]);
                   }else{
                        mergedIntervals.add(nextInterval);
                    }
               i++;
           }
           return mergedIntervals;
        }
}




