package leetcode.array;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-12-18
 * https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/description/
 * 123. 买卖股票的最佳时机 III
 */
public class stock3_123 {

    /* 两笔交易, 分别计算第一笔交易dp1[], 和第二笔交易dp2[]
     * 枚举 未优化
     */
    public int maxProfit(int[] prices) {
        int ans = 0;
        int len = prices.length;
        //dp1[i] 在0~i 做一次交易的最大利润
        int[] dp1 = new int[len];
        int minV = 0;
        for (int i = 0; i < len; i++) {
            minV = Math.min(minV, prices[i]);
            //两种可能性:在i卖出, 不在i卖出
            dp1[i] = Math.max(dp1[i-1], prices[i] - minV);
        }
        //dp2[i] 在0~i 做二次交易, 在i第二次交易卖出 的最大利润
        int[] dp2 = new int[len];
        for (int i = 1; i < len; i++) {
            //枚举第二次交易的买入时间
            for (int j = 0; j <= i; j++) {
                dp2[i] = Math.max(dp2[i], dp1[j] + prices[i] - prices[j]);
            }
            ans = Math.max(ans, dp2[i]);
        }

        return ans;
    }

    //枚举优化
    public int maxProfit1(int[] prices) {
        int ans = 0;
        int len = prices.length;
        //dp1[i] 在0~i 做一次交易的最大利润
        int[] dp1 = new int[len];
        dp1[0] = 0;
        int[] dp2 = new int[len];
        int minV = prices[0];
        for (int i = 1; i < len; i++) {
            minV = Math.min(minV, prices[i]);
            //两种可能性:在i卖出, 不在i卖出
            dp1[i] = Math.max(dp1[i-1], prices[i] - minV);
        }
        //dp2[i] 在0~i 做二次交易, 在i第二次交易卖出 的最大利润

        //观察dp2[i] = max(dp1[j]-prices[j]) + prices[i] (所有的枚举都要加prices[i])
        //只需辅助数组 best[i] = max(dp1[j]-prices[j])
        int[] best = new int[len];
        //best[i] 0~i范围上 所有 dp1[k]-prices[k]的最大值
        best[0] = dp1[0] - prices[0];
        for (int i = 1; i < len; i++) {
            best[i] = Math.max(best[i-1], dp1[i] - prices[i]);
        }
        for (int i = 1; i < len; i++) {
            dp2[i] = Math.max(dp2[i], best[i] + prices[i]);
            ans = Math.max(ans, dp2[i]);
        }
        return ans;
    }

    //多个循环合一块
    public int maxProfit2(int[] prices) {
        int ans = 0;
        int len = prices.length;
        //dp1[i] 在0~i 做一次交易的最大利润
        int[] dp1 = new int[len];
        dp1[0] = 0;
        int[] best = new int[len];
        //best[i] 0~i范围上 所有 dp1[k]-prices[k]的最大值
        best[0] = dp1[0] - prices[0];
        int[] dp2 = new int[len];
        int minV = prices[0];

        for (int i = 1; i < len; i++) {
            minV = Math.min(minV, prices[i]);
            //两种可能性:在i卖出, 不在i卖出
            dp1[i] = Math.max(dp1[i-1], prices[i] - minV);
            best[i] = Math.max(best[i-1], dp1[i] - prices[i]);
            dp2[i] = Math.max(dp2[i], best[i] + prices[i]);
            ans = Math.max(ans, dp2[i]);
        }
        return ans;
    }

    //空间压缩版本
    public int maxProfit3(int[] prices) {
        int ans = 0;
        int len = prices.length;
        int dp1 = 0;
        int minV = prices[0];
        int best = dp1-prices[0];
        int dp2 = 0;
        for (int i = 1; i < len; i++) {
            minV = Math.min(minV, prices[i]);

            dp1 = Math.max(dp1, prices[i] - minV);
            best = Math.max(best, dp1 - prices[i]);
            dp2 = Math.max(dp2, best + prices[i]);
            ans = Math.max(ans, dp2);
        }
        return ans;
    }
}
