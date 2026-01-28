package leetcode.dp;

import java.util.Arrays;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-10
 * https://leetcode.cn/problems/coin-change/?envType=study-plan-v2&envId=top-100-liked
 * 322. 零钱兑换
 */
public class coinChange_322 {

    public int coinChange(int[] coins, int amount) {
        int[] mem = new int[amount + 1];
        //不能初始化为Integer.Max 否则会溢出
        int max = amount + 1;
        Arrays.fill(mem, max);
        mem[0] = 0;
        for (int i = 0; i < coins.length; i++) {
            if (coins[i] <= amount)
                mem[coins[i]] = 1;
        }
        for (int i = 1; i <= amount; i++) {
            for (int j = 0; j < coins.length; j++) {
                if (coins[j] <= i) {
                    mem[i] = Math.min(mem[i], mem[i - coins[j]] + 1);
                }
            }
        }
        //mem[n] = min(mem[n-coins[i]]+1,... mem[n-coins[m]]+1)
        return mem[amount] > amount ? -1 : mem[amount];
    }

    public int coinChange_recur(int[] coins, int amount) {
        int[] mem = new int[amount];

        for (int i = 0; i < coins.length; i++) {
            if (coins[i] <= amount)
                mem[coins[i]-1] = 1;
        }
        //mem[n] = min(mem[n-coins[i]]+1,... mem[n-coins[m]]+1)
        //ans = recur_process(coins, amount);
        return recur_mem_process(coins, amount, mem);
    }
    //记忆化搜索：之前测试有超时的情况在
    public int recur_mem_process1(int[] coins, int amount, int[] mem) {
        if (amount == 0)
            return 0;
        //非法情况
        if (amount < 0) {
            return -1;
        }
        //注意 记忆化搜索法 case超时的问题在这
        //初始化都是0，非法的无法完成组合的情况填-1, 否则初始化的状态和尝试过后非法的状态重合
        if (mem[amount-1] != 0) {
            return mem[amount-1];
        }

        int minCoins = Integer.MAX_VALUE;
        for (int coin : coins) {
            int res = recur_mem_process1(coins, amount - coin, mem);
            if (res >= 0 && res < minCoins) {
                minCoins = 1 + res;
            }

        }

        minCoins = (minCoins == Integer.MAX_VALUE) ? -1 : minCoins;
        mem[amount-1] = minCoins;
        return minCoins;
    }

    public int recur_mem_process(int[] coins, int amount, int[] mem) {
        if (amount == 0)
            return 0;
        //非法情况
        if (amount < 0) {
            return -1;
        }
        if (mem[amount-1] != 0) {
            return mem[amount-1];
        }

        int minCoins = Integer.MAX_VALUE;
        for (int i = 0; i < coins.length; i++) {
            if (amount - coins[i] >= 0) {
                int p = 0;
                if (mem[amount - coins[i] - 1] != 0 && mem[amount - coins[i] - 1] != -1) {
                    p = mem[amount - coins[i] - 1] + 1;
                    System.out.println("p(amount:" + amount + ")" + ", p from mem:" + mem[amount- coins[i]]);
                } else if (mem[amount - coins[i] - 1] == -1) {
                    p = Integer.MAX_VALUE;
                } else {
                    p = recur_mem_process(coins, amount - coins[i], mem);
                    if (p != -1) {
                        p += 1;
                    } else {
                        p = Integer.MAX_VALUE;
                    }
                    System.out.println("p(amount:" + amount + ")" + ", p from process:" +p);
                }
                minCoins = Math.min(p, minCoins);
            }
            //否则不是一种合法的组合，不用尝试了
        }

        mem[amount - 1] = (minCoins == Integer.MAX_VALUE ? -1 : minCoins);
        System.out.println("p(amount:" + amount + ")" + ", minCoins:" + minCoins);
        return mem[amount - 1];
    }

    //需要返回的是 能组合amount的最少硬币数
    public int recur_process(int[] coins, int amount) {
        if (amount == 0)
            return 0;
        //非法情况
        if (amount < 0) {
            return -1;
        }

        int minCoins = Integer.MAX_VALUE;
        for (int i = 0; i < coins.length; i++) {
            if (amount - coins[i] >= 0) {
                minCoins = Math.min(recur_process(coins, amount - coins[i]) + 1, minCoins);
            }
            //否则不是一种合法的组合，不用尝试了
        }
        return minCoins;
    }

    public static void main(String[] args) {


        coinChange_322 test = new coinChange_322();
        int[] coins = {1, 2, 5};
        int ans = test.coinChange(coins, 11);

        /*int[] coins = {186,419,83,408};
        int ans = test.coinChange(coins, 6249);*/
        System.out.println("ans:" + ans);
    }
}
