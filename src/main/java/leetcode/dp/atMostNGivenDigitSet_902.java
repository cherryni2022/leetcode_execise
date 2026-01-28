package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-07-05
 * https://leetcode.cn/problems/numbers-at-most-n-given-digit-set/
 *
 * 给定一个按 非递减顺序 排列的数字数组 digits 。你可以用任意次数 digits[i] 来写的数字。例如，如果 digits = ['1','3','5']，我们可以写数字，如 '13', '551', 和 '1351315'。
 *
 * 返回 可以生成的小于或等于给定整数 n 的正整数的个数 。
 *
 *
 *
 * 示例 1：
 *
 * 输入：digits = ["1","3","5","7"], n = 100
 * 输出：20
 * 解释：
 * 可写出的 20 个数字是：
 * 1, 3, 5, 7, 11, 13, 15, 17, 31, 33, 35, 37, 51, 53, 55, 57, 71, 73, 75, 77.
 * 示例 2：
 *
 * 输入：digits = ["1","4","9"], n = 1000000000
 * 输出：29523
 * 解释：
 * 我们可以写 3 个一位数字，9 个两位数字，27 个三位数字，
 * 81 个四位数字，243 个五位数字，729 个六位数字，
 * 2187 个七位数字，6561 个八位数字和 19683 个九位数字。
 * 总共，可以使用D中的数字写出 29523 个整数。
 * 示例 3:
 *
 * 输入：digits = ["7"], n = 8
 * 输出：1
 *
 * 分析:n 是一个十进制的 k 位数
 * digitals.length = m
 * 1、所有位数小于k的由digitals构成的数都合法 =》m + m^2 + ...m^(k-1) 都合法
 * 2、考虑由digitals构成的合法的k位数
 */
public class atMostNGivenDigitSet_902 {

    public int atMostNGivenDigitSet(String[] digits, int n) {
        int m = digits.length;
        String s = Integer.toString(n);
        //k为n的位数
        int k = s.length();

        int[][] dp = new int[k+1][2];
        dp[0][1] = 1;
        //dp[i][0] 表示digitals构成的数 小于 n的前i位构成的数
        //dp[i][1] 表示digitals构成的数 等于 n的前i位构成的数
        for (int i = 1; i <= k; i++) {
            if (i > 1) {
                dp[i][0] = m + dp[i - 1][0] * m;
            }

            for (int j = 0; j < m; j++) {
                if (digits[j].charAt(0) == s.charAt(i - 1)) {
                    dp[i][1] = dp[i - 1][1];
                } else if (digits[j].charAt(0) < s.charAt(i - 1)) {
                    dp[i][0] += dp[i - 1][1];
                } else {
                    break;
                }
            }

        }

        return dp[k][0] + dp[k][1];
    }

    public int recur(String[] digits, int n, int currPos) {

        return 0;
    }
}
