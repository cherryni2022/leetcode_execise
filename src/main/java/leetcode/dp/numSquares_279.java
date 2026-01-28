package leetcode.dp;

import java.util.Arrays;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-11
 * https://leetcode.cn/problems/perfect-squares/?envType=study-plan-v2&envId=top-100-liked
 * 279. 完全平方数
 * 与 322. 零钱兑换 是一样的
 * 1 <= n <= 10^4
 */
public class numSquares_279 {

    /*
    * 由于 1 <= n <= 10^4
    * 则组成n的最多是[1,2,...100]的完全平方数
    * 即[1,4,9,16, .... 10000]
    * */

    public int numSquares(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int minn = Integer.MAX_VALUE;
            for (int j = 1; j * j <= i; j++) {
                minn = Math.min(minn, dp[i - j * j]);
            }
            dp[i] = minn + 1;
        }
        return dp[n];
    }

    public int numSquares1(int n) {
        int[] squares = new int[100];
        for (int i = 1; i <= 100; i++) {
            squares[i-1] = i * i;
        }

        int[] dp = new int[n+1];
        Arrays.fill(dp, 10001);
        dp[0] = 0;
        for (int j = 0; j < 100; j++) {
            if (squares[j] <= n)
                dp[squares[j]] = 1;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < 100; j++) {
                if (i > squares[j]) {
                    dp[i] = Math.min(dp[i], dp[i - squares[j]] + 1);
                }
            }
        }
        return dp[n] > n ? -1 : dp[n];
    }


    public static void main(String[] args) {
        numSquares_279 test = new numSquares_279();
        int ans = test.numSquares(13);
        System.out.println("ans: " + ans);
    }
}
