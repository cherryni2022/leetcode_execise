package leetcode.company;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-27
 * 左程云视频
 * https://www.bilibili.com/video/BV1DT411s7hp?p=5&spm_id_from=pageDriver&vd_source=e025868df21a8cbae39961bfb3268718
 */
public class meituan1 {

    public int arraySame(int[] A, int[] B) {
        int aLen = A.length;
        int bLen = B.length;
        int[][] dp = new int[aLen + 1][bLen + 1];
        //A 长度为0时
        for (int j = 1; j <= bLen; j++)
            dp[0][j] = B[j-1];
        for (int i = 1; i <= aLen; i++)
            dp[i][0] = A[i-1];

        for (int i = 1; i <= aLen; i++) {
            for (int j = 1; j <= bLen; j++) {
                //case1: A[i] == B[j] 被包含在case2中
                /*if (A[i] == B[j]) {
                    dp[i][j] = dp[i - 1][j - 1];
                }*/
                //case2: A[i]!= B[j]  A[i] -> B[j]
                dp[i][j] = dp[i-1][j-1] + Math.abs(A[i] - B[j]);

                //case3: 删掉B[j]
                dp[i][j] = Math.min(dp[i][j], dp[i][j-1] + B[j]);

                //case4: 删掉A[i]
                dp[i][j] = Math.min(dp[i][j], dp[i-1][j] + A[i]);

                //case5: 同时删掉A[i] B[j]
                dp[i][j] = Math.min(dp[i][j], dp[i-1][j-1] + A[i] + B[j]);
            }
        }
        return dp[aLen][bLen];
    }
}
