package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-07-07
 * https://leetcode.cn/problems/maximal-square/
 *
 * 在一个由 '0' 和 '1' 组成的二维矩阵内，找到只包含 '1' 的最大正方形，并返回其面积。
 *
 */
public class maximalSquare_221 {

    //dp思路 dp[i][j] 代表以(i,j)为右下角的只包含1的最大正方形边长(不需要记面积)
    // = min(dp[i][j-1], dp[i-1,j], dp[i-1][j-1]) + 1

    public int maximalSquare(char[][] matrix) {
        int maxLen = 0;
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return maxLen;
        }

        int rowN = matrix.length;
        int colN = matrix[0].length;

        int[][] dp = new int[rowN][colN];

        dp[0][0] = matrix[0][0] == 1 ? 1 : 0;
        for (int i = 0; i < rowN; i++) {
            for (int j = 0; j < colN; j++) {
                if (matrix[i][j] == '1') {
                    if (i == 0 || j == 0) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = Math.min(Math.min(dp[i - 1][j], dp[i][j - 1]), dp[i - 1][j - 1]) + 1;
                    }
                    maxLen = Math.max(maxLen, dp[i][j]);
                }
            }
        }

        return maxLen * maxLen;
    }

}
