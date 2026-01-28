package leetcode.dp;

import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-07-12
 * https://leetcode.cn/problems/triangle/description/
 *
 * 120. 三角形最小路径和
 *
 * 给定一个三角形 triangle ，找出自顶向下的最小路径和。
 *
 * 每一步只能移动到下一行中相邻的结点上。相邻的结点 在这里指的是 下标 与
 * 上一层结点下标 相同或者等于 上一层结点下标 + 1 的两个结点。
 * 也就是说，如果正位于当前行的下标 i ，那么下一步可以移动到下一行的下标 i 或 i + 1 。
 *
 * 构建graph 或者 思想是graph, 路径遍历
 *
 * 思路一:dp
 * dp[i][j] 代表到 位置 (i,j) 为结束 最小路径和
 * 这里的位置 (i,j) 指的是三角形中第 i 行第 j 列（均从 0 开始编号）的位置。
 * dp[i][j] = min(dp[i-1][j-1], dp[i-1][j]) + triangle[i][j]
 */
public class trigleminimumTotal_120 {

    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        //int maxCol = triangle.get(triangle.size()-1).size();
        int[][] dp = new int[n][n];
        dp[0][0] = triangle.get(0).get(0);

        for (int i = 1; i < n; i++) {
            dp[i][0] = dp[i - 1][0] + triangle.get(i).get(0);
            for (int j = 1; j < i; j++) {
                dp[i][j] = Math.min(dp[i - 1][j - 1], dp[i - 1][j]) + triangle.get(i).get(j);
            }
            dp[i][i] = dp[i - 1][i - 1] + triangle.get(i).get(i);
        }

        int minTotal = dp[n - 1][0];
        for (int i = 1; i < n; ++i) {
            minTotal = Math.min(minTotal, dp[n - 1][i]);
        }
        return minTotal;
    }

    //dp + 空间优化 一个一维数组就可以
    public int minimumTotal2(List<List<Integer>> triangle) {
        int n = triangle.size();
        //int maxCol = triangle.get(triangle.size()-1).size();
        int[][] dp = new int[2][n];
        dp[0][0] = triangle.get(0).get(0);

        for (int i = 1; i < n; ++i) {
            int curr = i % 2;
            int prev = 1 - curr;
            dp[curr][0] = dp[prev][0] + triangle.get(i).get(0);
            for (int j = 1; j < i; ++j) {
                dp[curr][j] = Math.min(dp[prev][j - 1], dp[prev][j]) + triangle.get(i).get(j);
            }
            dp[curr][i] = dp[prev][i - 1] + triangle.get(i).get(i);
        }
        int minTotal = dp[(n - 1) % 2][0];
        for (int i = 1; i < n; ++i) {
            minTotal = Math.min(minTotal, dp[(n - 1) % 2][i]);
        }
        return minTotal;
    }

}
