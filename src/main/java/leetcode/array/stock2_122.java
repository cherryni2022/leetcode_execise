package leetcode.array;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-12-18
 * https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-ii/description/
 * 122. 买卖股票的最佳时机 II
 *
 * 对比121题可以一直不停地买卖, 总利润最大
 * 价格波动曲线,总是在每个波谷最低买, 波峰卖 --- 抓住所有的上坡
 */
public class stock2_122 {

    public int maxProfit(int[] prices) {
        int ans = 0;
        for (int i = 1; i < prices.length; i++) {
            ans += Math.max(prices[i] - prices[i-1], 0);
        }

        return ans;
    }
}
