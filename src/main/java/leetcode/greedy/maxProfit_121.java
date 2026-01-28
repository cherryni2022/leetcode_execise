package leetcode.greedy;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-14
 * https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/?envType=study-plan-v2&envId=top-100-liked
 * 121. 买卖股票的最佳时机
 */
public class maxProfit_121 {
    /*
    * */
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

    public static void main(String[] args) {
        maxProfit_121 test = new maxProfit_121();
//        int[] prices = {7,1,5,3,6,4};
//        int[] prices = {7,6,4,3,1};
        int[] prices = {1,4,2};
        int ans = test.maxProfit(prices);
        System.out.println("ans:" + ans);
    }

}
