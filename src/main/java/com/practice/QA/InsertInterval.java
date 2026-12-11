package com.practice.QA;

// Example 1:
// Input: intervals = [[1,3],[6,9]], newInterval = [2,5]
// Output: [[1,5],[6,9]]

// Example 2:
// Input: intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
// Output: [[1,2],[3,10],[12,16]]
// Explanation: Because the new interval [4,8] overlaps with [3,5],[6,7],[8,10].
// Constraints:
// 0 <= intervals.length <= 104
// intervals[i].length == 2
// 0 <= starti <= endi <= 105

// Example 3 :
// [3,5,7,8,10,12] new [1,6] then out [1,6,7,8,10,12]

import java.util.*;
public class InsertInterval {
    public static void main(String[] args) {
        // Example 3
        int[] intervals = {3, 5, 7, 8, 10, 12};
        int[] newInterval = {1, 6};
        int[] result = insert(intervals, newInterval);
        System.out.println(Arrays.toString(result));
    }
    public static int[] insert(int[] intervals, int[] newInterval) {
        List<int[]> merged = new ArrayList<>();
        int start = newInterval[0];//1
        int end = newInterval[1];//6
        boolean inserted = false;
        for (int i = 0; i < intervals.length; i += 2) { //i=0,2,4,6
            int currStart = intervals[i];
            int currEnd = intervals[i + 1];//
            // Current interval is completely before new interval
            if (currEnd < start) {//2<1-F;3<1-F
                merged.add(new int[]{currStart, currEnd});
            }
            // Current interval is completely after new interval
            else if (currStart > end) {//1<6-F;3<6-F
                if (!inserted) {
                    merged.add(new int[]{start, end});
                    inserted = true;
                }
                merged.add(new int[]{currStart, currEnd});
            }
            // Overlapping intervals
            else {
                start = Math.min(start, currStart);//(1,1)-->1;(1,3)-->1
                end = Math.max(end, currEnd);//(6,2)-->6;(6,5)-->6
            }
        }
        if (!inserted) {
            merged.add(new int[]{start, end});
        }
        // Flatten result
        int[] result = new int[merged.size() * 2];
        int index = 0;
        for (int[] interval : merged) {
        result[index++] = interval[0];
        result[index++] = interval[1];
        }
        return result;
    }
}