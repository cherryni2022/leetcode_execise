package leetcode.interval;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-23
 * https://leetcode.cn/problems/minimum-number-of-arrows-to-burst-balloons/?envType=study-plan-v2&envId=top-interview-150
 * 452. 用最少数量的箭引爆气球
 * 有一些球形气球贴在一堵用 XY 平面表示的墙面上。墙面上的气球记录在整数数组 points ，其中points[i] = [xstart, xend] 表示水平直径在 xstart 和 xend之间的气球。你不知道气球的确切 y 坐标。
 *
 * 一支弓箭可以沿着 x 轴从不同点 完全垂直 地射出。在坐标 x 处射出一支箭，若有一个气球的直径的开始和结束坐标为 xstart，xend， 且满足  xstart ≤ x ≤ xend，则该气球会被 引爆 。可以射出的弓箭的数量 没有限制 。 弓箭一旦被射出之后，可以无限地前进。
 *
 * 给你一个数组 points ，返回引爆所有气球所必须射出的 最小 弓箭数 。
 *
 * 思路: 所有区间按start 从小到大排序, 找到所有重叠区域(涉及最多区间的部分)
 */
public class findMinArrowShots_452 {
    public int findMinArrowShots(int[][] points) {
        if (points.length == 0) {
            return 0;
        }
        Arrays.sort(points, new Comparator<int[]>() {
            public int compare(int[] point1, int[] point2) {
                if (point1[0] > point2[0]) {
                    return 1;
                } else if (point1[0] < point2[0]) {
                    return -1;
                } else {
                    return 0;
                }
            }
        });

        for (int i = 0; i < points.length; i++) {
            System.out.println("point " + i + ":" + points[i][0] + "," + points[i][1]);
        }

        int arrows = 0;
        int[] interval = points[0];
        for (int i = 1; i < points.length; i++) {
            int[] curr = points[i];
            if (curr[0] <= interval[1])  {
//                System.out.println("curr:" + + curr[0] +"," + curr[1] +
//                                ", interval:" + interval[0] + "," + interval[1] +
//                        " intersact,new interval:" + curr[0] + "," + Math.min(interval[1], curr[1]));
                //与之前的区间有交集 更新交集区间
                interval[0] = curr[0];
                interval[1] = Math.min(interval[1], curr[1]);
            } else {
                //与之前的区间没有交集结算之前的
                arrows++;
                interval = curr;
            }
        }
        arrows++;
        System.out.println("arrows:" + arrows);
        return arrows;
    }

    public int[] intersact(int[] x, int[] y) {
        int[] ret = new int[2];
        //x_0 < y_0: 两个区间交集 max(x_0, y_0) ~ min(x_1, y_1)
        if (y[0] <= x[1]) {
            ret[0] = y[0];
            ret[1] = Math.min(x[1], y[1]);
        }
        return ret;
    }

    public static void main(String[] args) {
        //int[][] points = {{-2147483646,-2147483645},{2147483646,2147483647}};
        int[][] points = {{10,16},{2,8},{1,6},{7,12}};
        findMinArrowShots_452 test = new findMinArrowShots_452();
        int ans = test.findMinArrowShots(points);
        System.out.println("ans:" + ans);
    }
}
