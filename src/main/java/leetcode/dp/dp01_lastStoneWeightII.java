package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-24
 * https://leetcode.cn/problems/last-stone-weight-ii/
 * 最后一块石头的重量 II
 */
public class dp01_lastStoneWeightII {

    //1、尽量选差值最小的一对数
    //两个集合A,B  让A,B都 尽量靠近sum/2
    public int lastStoneWeightII(int[] stones) {
        int ans = 0;
        int sum = 0;
        for (int num : stones) {
            sum += num;
        }
        int near = find(stones, sum >>1);
        return sum - near - near;
    }

    //stone中找一个 子集 累加和不超过t，但是最接近t的累加和是多少
    public int find(int[] stones, int t) {
        int[] dp = new int[t+1];
        for (int num : stones) {
            for (int j = t; j>=num; j--) {
                //dp[i][j] = Math.max(dp[i-1][j], dp[i-1][j-num]+num);
                dp[j] = Math.max(dp[j], dp[j-num] + num);
            }
        }
        return dp[t];
    }

    public static void main(String[] args) {

    }
}
