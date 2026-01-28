package leetcode.array;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-12-18
 * https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/
 * 121. 买卖股票的最佳时机
 */
public class stock1_121 {


    public int maxProfit(int[] prices) {
        int minprice = Integer.MAX_VALUE;
        int maxprofit = 0;
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minprice) {
                minprice = prices[i];
            } else if (prices[i] - minprice > maxprofit) {
                maxprofit = prices[i] - minprice;
            }
        }
        return maxprofit;
    }

    public static int maxProfit1(int[] prices) {
        int ans = 0;
        for (int i = 1, min = prices[0]; i < prices.length; i++) {
            // min : 0...i范围上的最小值
            min = Math.min(min, prices[i]);
            ans = Math.max(ans, prices[i] - min);
        }
        return ans;
    }
}
