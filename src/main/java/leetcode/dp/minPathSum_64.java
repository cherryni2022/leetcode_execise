package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-13
 * https://leetcode.cn/problems/minimum-path-sum/?envType=study-plan-v2&envId=top-100-liked
 * 64. 最小路径和
 */
public class minPathSum_64 {
    public int minPathSum(int[][] grid) {
        int N = grid.length;
        int M = grid[0].length;

        int[][] dp = new int[N][M];
        dp[N-1][M-1] = grid[N-1][M-1];
        //最后一行
        for (int col = M-2; col >= 0; col--) {
            dp[N-1][col] = dp[N-1][col+1] + grid[N-1][col];
        }
        //最后一列
        for (int row = N-2; row >= 0; row--) {
            dp[row][M-1] = dp[row+1][M-1] + grid[row][M-1];
        }

        for (int row = N-2; row >=0; row--) {
            for (int col = M-2; col >=0; col--) {
                dp[row][col] = Math.min(dp[row+1][col], dp[row][col+1]) +
                        grid[row][col];
            }
        }
        return dp[0][0];
    }

    public static void main(String[] args) {
        minPathSum_64 test = new minPathSum_64();
        int[][] grid = {{1,3,1},{1,5,1},{4,2,1}};
        int ans = test.minPathSum(grid);
        System.out.println("ans:" + ans);
    }
}
