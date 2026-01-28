package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-07-07
 * https://leetcode.cn/problems/unique-paths-ii/
 * 63. 不同路径 II
 * 一个机器人位于一个 m x n 网格的左上角 （起始点在下图中标记为 “Start” ）。
 *
 * 机器人每次只能向下或者向右移动一步。机器人试图达到网格的右下角（在下图中标记为 “Finish”）。
 *
 * 现在考虑网格中有障碍物。那么从左上角到右下角将会有多少条不同的路径？
 *
 * 网格中的障碍物和空位置分别用 1 和 0 来表示。
 *
 */
public class uniquePathsWithObstacles_63 {

    //非递归 dp方案
    //f(n,n)  f(r,c) = f(r,c-1)(obstacleGrid[r][c-1]!=1)
    // + f(r-1,c)  (obstacleGrid[r-1][c]!=1)

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int rowN = obstacleGrid.length;
        int colN = obstacleGrid[0].length;
        int[] dp = new int[colN];
        dp[0] = obstacleGrid[0][0] == 0 ? 1 : 0;
        for (int i = 0; i < rowN; i++) {
            for (int j = 0; j < colN; j++) {
                if (obstacleGrid[i][j] == 1) {
                    dp[j] = 0;
                    continue;
                }


                if (j - 1 >= 0 && obstacleGrid[i][j-1] != 1)
                    dp[j] += dp[j-1];
            }
        }
        return dp[colN-1];
    }

    public int uniquePathsWithObstacles1(int[][] obstacleGrid) {
        int rowN = obstacleGrid.length;
        int colN = obstacleGrid[0].length;
        int[][] dp = new int[rowN][colN];
        dp[0][0] = obstacleGrid[0][0] == 0 ? 1 : 0;
        for (int i = 0; i < rowN; i++) {
            for (int j = 0; j < colN; j++) {
                if (obstacleGrid[i][j] == 1) {
                    dp[i][j] = 0;
                    continue;
                }

                if (i - 1 >= 0 && obstacleGrid[i-1][j] != 1)
                    dp[i][j] += dp[i-1][j];
                if (j - 1 >= 0 && obstacleGrid[i][j-1] != 1)
                    dp[i][j] += dp[i][j-1];
            }
        }
        return dp[rowN-1][colN-1];
    }


    //递归方案 当n较大 会超时
    public int uniquePathsWithObstacles_recur(int[][] obstacleGrid) {

        if (obstacleGrid.length == 0 || obstacleGrid[0].length == 0 || obstacleGrid[0][0] == 1)
            return 0;

        int ans = recur(obstacleGrid, 0, 0, obstacleGrid.length, obstacleGrid[0].length);
        return ans;
    }

    public int recur(int[][] obstacleGrid, int rIdx, int cIdx, int rowN, int colN) {
        if (rIdx == rowN-1 && cIdx == colN-1) {
            if (obstacleGrid[rIdx][cIdx] == 1)
                return 0;
            return 1;
        }


        int ans = 0;
        if (rIdx < rowN-1 && obstacleGrid[rIdx+1][cIdx] != 1) {
            ans += recur(obstacleGrid, rIdx+1, cIdx, rowN, colN);
        }

        if (cIdx < colN - 1 && obstacleGrid[rIdx][cIdx + 1] != 1) {
            ans += recur(obstacleGrid, rIdx, cIdx+1, rowN, colN);
        }

        return ans;
    }
}
