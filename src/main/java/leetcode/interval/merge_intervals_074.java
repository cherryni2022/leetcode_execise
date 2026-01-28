package leetcode.interval;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-13
 */
/*
示例 1：
输入：intervals = [[2,6],[1,3],[8,10],[15,18]]
输出：[[1,6],[8,10],[15,18]]
解释：区间 [1,3] 和 [2,6] 重叠, 将它们合并为 [1,6].
* */

public class merge_intervals_074 {

    public static int[][] merge(int[][] intervals) {

        //1、按start排序
        Arrays.sort(intervals, 0, intervals.length, (a,b) -> a[0] - b[0]);
        ArrayList<int[]> result = new ArrayList<>();

        //int[][] result = new int[intervals.length][2];
        int index = 0;
        //2、currOverlapStart 当前重叠区间的start,currOverlapEnd当前重叠区间最大end, 遍历intervals
        result.add(intervals[0]);

        for (int[] interval : intervals) {
            //a. 当前interval start <= currEnd, 扩充正在找的重叠区间
            if (interval[0] <= result.get(index)[1]) {
                //result[index][1] = Math.max(end, result[index][1]);
                if (interval[1] > result.get(index)[1]) {
                    result.get(index)[1] = interval[1];
                }
            } else {
                //b. 当前interval start > currEnd, 终结当前overlap区间,重新开始记录new overlap
                result.add(interval);
                index++;
            }
        }
        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {
        int[][] intervals = {{2,3},{2,2},{3,3},{1,3},{5,7},{2,2},{4,6}};
        int[][] result = merge(intervals);
        for (int[] one : result) {
            System.out.println(one[0] + "," + one[1]);
        }
    }
}
