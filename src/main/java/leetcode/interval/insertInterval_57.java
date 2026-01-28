package leetcode.interval;

import java.util.ArrayList;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-19
 * https://leetcode.cn/problems/insert-interval/?envType=study-plan-v2&envId=top-interview-150
 * 57. 插入区间
 * 给你一个 无重叠的 ，按照区间起始端点排序的区间列表 intervals，其中 intervals[i] = [starti, endi] 表示第 i 个区间的开始和结束，并且 intervals 按照 starti 升序排列。同样给定一个区间 newInterval = [start, end] 表示另一个区间的开始和结束。
 *
 * 在 intervals 中插入区间 newInterval，使得 intervals 依然按照 starti 升序排列，且区间之间不重叠（如果有必要的话，可以合并区间）。
 *
 * 返回插入之后的 intervals。
 *
 * 注意 你不需要原地修改 intervals。你可以创建一个新数组然后返回它。
 */
public class insertInterval_57 {
    //1、与intervals中有交集情况:找 end_i >= start_new && start_j <= end_new
    public int[][] insert(int[][] intervals, int[] newInterval) {
        //int[][] ans = new int[intervals.length+1][2];
        int i = 0;
        int[] mergedInterval = new int[2];
        if (intervals.length == 0) {
            int[][] ret = new int[1][2];
            ret[0] = newInterval;
            return ret;
        }
        List<int[]> ans = new ArrayList<>();
        //最少是newInterval 其他情况再扩充 update mergedInterval
        mergedInterval = newInterval;
        //0 未开始, 1开始扩展中, 2结束
        short mergedStatus = 0;
        while (i < intervals.length) {
            if (intervals[i][1] < newInterval[0]) {
                //end_i < start_new
                ans.add(intervals[i++]);
                System.out.println("intervals[i][1] < newInterval[0] i:" + i + ", " +
                        "["+intervals[i][0] + "," + intervals[i][1] + "]");
            } else if (newInterval[1] < intervals[i][0]) {
                // end_new < start_i

                //newInterval 与当前interval不相交
                //可能1: start_new 与前面的interval相交
                //可能2: start_new 未与前面的任何interval相交
                if (mergedStatus != 2) {
                    ans.add(mergedInterval);
                    mergedStatus = 2;
                }
                ans.add(intervals[i++]);
            } else if (intervals[i][0] <= newInterval[0] && newInterval[1] <= intervals[i][1]) {
                mergedInterval[0] = intervals[i][0];
                mergedInterval[1] = intervals[i][1];
                ans.add(mergedInterval);
                mergedStatus = 2;
                i++;
            } else if (newInterval[0] >= intervals[i][0] && newInterval[0] <= intervals[i][1]) {
                //start_new >= start_i && start_new <= end_i

                mergedInterval[0] = intervals[i][0];
                mergedInterval[1] = newInterval[1];
                mergedStatus = 1;
                System.out.println("start_i <= start_new&&end_i >= start_new:[" +intervals[i][1]
                        + ">=" + newInterval[0] + "] start mergedInterval now:"
                        + mergedInterval[0] + "," +
                        mergedInterval[1]);
                i++;

            } else if (intervals[i][0] <= newInterval[1] && newInterval[1] <= intervals[i][1]) {
                mergedInterval[1] = intervals[i][1];
                mergedStatus = 2;
                System.out.println("start_i <= end_new&&end_i >= end_new:[" +intervals[i][1]
                        + ">=" + newInterval[1] + "] end mergedInterval now:"
                        + mergedInterval[0] + "," +
                        mergedInterval[1]);
                ans.add(mergedInterval);
                i++;
            } else {
                // start_i < start_new && end_new < end_i
                System.out.println("other case i:" + i + ", " +
                        "["+intervals[i][0] + "," + intervals[i][1] + "]");

                i++;
            }
        }
        System.out.println("interval i:" + i);

        if (mergedStatus != 2)
            ans.add(mergedInterval);

        System.out.println("finish");
        int[][] ret = new int[ans.size()][2];
        for (int m = 0; m < ans.size(); m++) {
            ret[m] = ans.get(m);
        }
        return ret;
    }

    //代码简洁一些
    public int[][] insert2(int[][] intervals, int[] newInterval) {
        int left = newInterval[0];
        int right = newInterval[1];
        boolean placed = false;
        List<int[]> ansList = new ArrayList<int[]>();
        for (int[] interval : intervals) {
            if (interval[0] > right) {
                // 在插入区间的右侧且无交集
                if (!placed) {
                    ansList.add(new int[]{left, right});
                    placed = true;
                }
                ansList.add(interval);
            } else if (interval[1] < left) {
                // 在插入区间的左侧且无交集
                ansList.add(interval);
            } else {
                // 与插入区间有交集，计算它们的并集
                left = Math.min(left, interval[0]);
                right = Math.max(right, interval[1]);
            }
        }
        if (!placed) {
            ansList.add(new int[]{left, right});
        }
        int[][] ans = new int[ansList.size()][2];
        for (int i = 0; i < ansList.size(); ++i) {
            ans[i] = ansList.get(i);
        }
        return ans;
    }

    public static void main(String[] args) {
        insertInterval_57 test = new insertInterval_57();
//        int[][] intervals = {{1,3},{6,9}};
//        int[] newInterval = {2,5};
//        int[][] intervals = {{1,2},{3,5},{6,7},{8,10},{12,16}};
//        int[] newInterval = {4,8};

        int[][] intervals = {{1,5}};
        int[] newInterval = {2,3};

        int[][] ans = test.insert(intervals, newInterval);
        for (int i = 0; i < ans.length; i++) {
            System.out.println(ans[i][0] + "," + ans[i][1]);
        }
    }
}
