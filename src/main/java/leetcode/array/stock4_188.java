package leetcode.array;

import java.util.Arrays;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-12-18
 * https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iv/
 * 188. 买卖股票的最佳时机 IV
 * 对比stock3 交易次数k次
 * 根据买卖的情况计算并记录:
 *
 * buy[i][j] 在price[0~i] 进行了j笔交易,并且最后手上持有股票的
 * (即j+1笔交易还未完成,只是买了)最大利润
 *
 * sell[i][j] 在price[0~i] 进行j笔交易, 手上不持有股票,即最后一笔买卖都完成
 *
 * buy[i][j]:
 * 1、最后手上持有的股票是在第i天买的
 * 2、不是在第i天买的
 * buy[i][j] = max(buy[i-1][j], sell[i-1][j] - prices[i])
 *
 * sell[i][j]:
 * 1、在第i天卖出
 * 2、不在第i天卖出
 * sell[i][j] = max(buy[i-1][j-1] + prices[i], sell[i-1][j])
 *
 * buy[0][0]
 */
public class stock4_188 {

    public int maxProfit(int k, int[] prices) {

        if (prices == null || prices.length == 0)
            return 0;
        int n = prices.length;
        /*
        * 本题中 k 的最大值可以达到10^9,然而这是毫无意义的，因为n天最多只能进行n/2 笔交易
        * 取较小值之后再进行动态规划
        * */
        k = Math.min(k, n / 2);
        int[][] buy = new int[n][k+1];
        int[][] sell = new int[n][k+1];

        //在第0天做 j=1~k 笔交易都是无效的,设置为MIN_VALUE
        buy[0][0] = -prices[0];
        sell[0][0] = 0;
        for (int j = 1; j <= k; j++) {
            buy[0][j] = Integer.MIN_VALUE;
            sell[0][j] = Integer.MIN_VALUE;
        }



        for (int i = 1; i < n; i++) {
            buy[i][0] = Math.max(buy[i - 1][0], sell[i - 1][0] - prices[i]);
            for (int j = 1; j <= k; j++) {
                buy[i][j] = Math.max(sell[i-1][j] - prices[i], buy[i-1][j]);
                sell[i][j] = Math.max(buy[i-1][j-1] + prices[i], sell[i-1][j]);
            }
        }

        int maxPro = 0;
        for (int i = 0; i <= k; i++) {
            maxPro = sell[n-1][i] > maxPro ? sell[n-1][i] : maxPro;
        }

        return Arrays.stream(sell[n - 1]).max().getAsInt();
    }
}
