package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-13
 * https://leetcode.cn/problems/edit-distance/?envType=study-plan-v2&envId=top-100-liked
 * 72. 编辑距离
 */
public class minDistance_72 {
    public int minDistance(String word1, String word2) {
        int ans = 0;

        int s1Len = word1.length();
        int s2Len = word2.length();
        int[][] dp = new int[s1Len+1][s2Len+1];
        for (int i = 1; i <= s2Len; i++) {
            dp[0][i] = i;
        }
        for (int i = 1; i <= s1Len; i++) {
            dp[i][0] = i;
        }

        for (int i = 1; i <= s1Len; i++) {
            for (int j = 1; j <= s2Len; j++) {
                dp[i][j] = Math.min(dp[i-1][j],dp[i][j-1]) + 1;
                if (word1.charAt(i-1) == word2.charAt(j-1)) {
                    dp[i][j] = Math.min(dp[i][j], dp[i-1][j-1]);
                } else {
                    dp[i][j] = Math.min(dp[i][j], dp[i-1][j-1]+1);
                }
            }
        }

        return dp[s1Len][s2Len];
    }

    public int recur_process(String s1, String s2) {
        int s1_len = s1.length();
        int s2_len = s2.length();
        //s1插入
        if (s1.length() == 0)
            return s2.length();
        //s1删除
        if (s2.length() == 0)
            return s1.length();
        int ans = Integer.MAX_VALUE;
        int p1 = recur_process(s1.substring(0, s1_len-1), s2.substring(0, s2_len-1));
        if (s1.charAt(s1_len-1) == s2.charAt(s2_len-1)) {
            //最后的字符对应上不操作
            ans = p1;
        } else {
            //case2: 替换s1, s2 last
            ans = p1 + 1;
        }
        //case1: 删除s1 最后字符
        int p2 = recur_process(s1.substring(0, s1_len-1), s2.substring(0, s2_len)) + 1;

        //case3: 插入s1  s2的last,然后考虑s1,s2-1
        int p4 = recur_process(s1.substring(0, s1_len), s2.substring(0, s2_len-1)) + 1;
        ans = Math.min(ans, Math.min(p2, p4));
        return ans;
    }

    public static void main(String[] args) {
        minDistance_72 test = new minDistance_72();
        String word1 = "horse", word2 = "ros";
        int ans = test.minDistance(word1, word2);
        System.out.println("ans:" + ans);
    }
}
