package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-13
 * https://leetcode.cn/problems/unique-paths/?envType=study-plan-v2&envId=top-100-liked
 * 62. 不同路径
 */
public class uniquePaths_62 {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < n; i++)
            dp[m-1][i] = 1;
        for (int i = 0; i < m; i++)
            dp[i][n-1] = 1;
        for (int i = m - 2; i >=0; i--) {
            for (int j = n - 2; j>=0; j--) {
                dp[i][j] = dp[i+1][j] + dp[i][j+1];
            }
        }
        return dp[0][0];
    }

    public int recur_findPath(int m, int n, int row, int col) {
        if (row == m-1 || col == n-1) {
            return 1;
        }
        return recur_findPath(m, n, row+1, col) + recur_findPath(m,n, row, col+1);
    }

    public static void main(String[] args) {
        uniquePaths_62 test = new uniquePaths_62();
        int ans = test.uniquePaths(5,10);
        System.out.println("ans:" + ans);
    }
}
