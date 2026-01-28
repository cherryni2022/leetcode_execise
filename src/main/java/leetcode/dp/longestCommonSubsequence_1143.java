package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-13
 * https://leetcode.cn/problems/longest-common-subsequence/?envType=study-plan-v2&envId=top-100-liked
 * 1143. 最长公共子序列
 */
public class longestCommonSubsequence_1143 {
    public int longestCommonSubsequence(String text1, String text2) {
        if (text1 == null || text1.length() == 0
                || text2 == null || text1.length() == 0) {
            return 0;
        }

        char[] s1 = text1.toCharArray();
        char[] s2 = text2.toCharArray();
        int N = s1.length;
        int M = s2.length;
        int[][] dp = new int[N+1][M+1];

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= M; j++) {
                dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);
                if (s1[i-1] == s2[j-1]) {
                    dp[i][j] = Math.max(dp[i - 1][j - 1] + 1, dp[i][j]);
                }
            }
        }
        return dp[N][M];
    }

    public int process(char[] s1, char[] s2, int s1_idx, int s2_idx) {
        if (s1_idx < 0 || s2_idx < 0)
            return 0;

        int ans = 0;
        int p1 = process(s1, s2, s1_idx - 1, s2_idx - 1);
        int p2 = process(s1, s2, s1_idx - 1, s2_idx);
        int p3 = process(s1, s2, s1_idx, s2_idx - 1);
        ans = Math.max(p2, p3);
        if (s1[s1_idx] == s2[s2_idx]) {
            int p4 = 1 + p1;
            ans = Math.max(ans, p4);
        }

        return ans;
    }

    public static void main(String[] args) {
        longestCommonSubsequence_1143 test = new longestCommonSubsequence_1143();
        String s1 = "";
        String s2 = "";
        int ans = test.longestCommonSubsequence(s1, s2);
        System.out.println("ans:" + ans);
    }
}
