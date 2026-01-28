package leetcode.dp;

import java.util.HashMap;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-23
 * https://leetcode.cn/problems/target-sum/
 * 数组nums,每个数前 可以用 + 或 -, 最终表达式的值=target的方法数
 */
public class dp_findTargetSumWays {

    public static int MAXN = 10001;


    // 普通尝试，暴力递归版
    public static int findTargetSumWays1(int[] nums, int target) {
        int len = nums.length;
        //return recur(nums, len-1, target);
        return f1(nums, target, 0, 0);
    }

    public int recur(int[] nums, int index, int target) {
        if (index < 0 && target == 0) {
            return 1;
        }

        //nums[index] 取+
        int p1 = recur(nums, index-1, target - nums[index]);
        //nums[index] 取-
        int p2 = recur(nums, index-1, target + nums[index]);
        return p1 + p2;
    }

    // nums[0...i-1]范围上，已经形成的累加和是sum
    // nums[i...]范围上，每个数字可以标记+或者-
    // 最终形成累加和为target的不同表达式数目
    public static int f1(int[] nums, int target, int i, int sum) {
        if (i == nums.length) {
            return sum == target ? 1 : 0;
        }
        return f1(nums, target, i + 1, sum + nums[i]) + f1(nums, target, i + 1, sum - nums[i]);
    }

    // 普通记忆化搜索
    public int findTargetSumWays2(int[] nums, int target) {
        int len = nums.length;
        HashMap<Integer,HashMap<Integer, Integer>> dp = new HashMap<>();

        return f2(nums, target, 0, 0, dp);
    }

    public int f2(int[] nums, int target, int i, int sum,
            HashMap<Integer,HashMap<Integer, Integer>> dp) {
        if (i == nums.length) {
            return sum == target ? 1 : 0;
        }
        if (dp.containsKey(i) && dp.get(i).containsKey(sum)) {
            return dp.get(i).get(sum);
        }

        int ans = f2(nums, target, i + 1, sum + nums[i], dp)
                  + f2(nums, target, i + 1, sum - nums[i], dp);
        dp.putIfAbsent(i, new HashMap<>());
        dp.get(i).put(sum, ans);
        return ans;

    }

    //平移等价性
    public int findTargetSumWays3(int[] nums, int target) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        if (target < -sum || target > sum) {
            return 0;
        }
        int doubleSum = 2*sum;
        int n = nums.length;
        // -sum <= target <= sum
        // 0 <= target + sum <= 2*sum
        int[][] dp = new int[n+1][2*sum + 1];
        dp[n][target+sum] = 1;
        for (int i = n-1; i >=0; i--) {
            for (int j = 0; j <= doubleSum; j++) {
                //dp[i][j] = dp[i+1][j-nums[i]] + dp[i+1][j+nums[i]];
                if (j - nums[i] >=0) {
                    dp[i][j] = dp[i+1][j - nums[i]];
                }
                if (j + nums[i] <= doubleSum) {
                    dp[i][j] += dp[i+1][j + nums[i]];
                }
            }
        }
        //原本ans应该是dp[0][0]
        return dp[0][sum];
    }

    //返回多少种方法=target
    //一个集合A sum(A) = (target + 数组所有数的累加和) / 2
    //至此已经转化为01背包问题了
    public int findTargetSumWays4(int[] nums, int target) {

        //如果target < 0, 整个问题 findTargetSumWays(nums, -target) 是等效的
        //如何避免中间过程target 为负数

        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        //target的奇偶性与sum要一致
        if (sum < target || ((target & 1) ^ (sum & 1)) == 1) {
            return 0;
        }
        //在nums中选一个 子集A
        //sum(A) = (target + 数组所有数的累加和) / 2

        return subSets(nums, (target + sum) >> 1);
    }

    //nums 中多少种不同子集的累加和为target
    //选nums[i]或不选
    //大的思路：n样东西都要看一遍 index 从1~n或n~1 都无所谓
    //dp[i][j] 表示考虑index 从i~n-1 累加和为j的 有多少不同子集
    //dp[i][j] = dp[i+1][j] + dp[i+1][j-nums[i]]
    //初始化: dp[n][0] = 1, 其他targetSum的情况下dp[n][j] = 0
    //ans = dp[0][targetSum] 表示index 0~n-1 累加和为targetSum有多少不同子集
    //初始化表示：n样东西什么都还没选时, targetSum=0 存在一个子集即空集{}
    // 其实这里是将nums 从n-1 ->0 方向看

    //也可以将nums 从0~n-1 方向看
    // dp[i][j] 表示选前i个数 累加和为j有多少不同子集
    // 那么初始化dp[0][0] = 1, dp[0][其他]=0
    // dp[i][j] = dp[i-1][j] + dp[i-1][j-nums[i-1]]
    // 最终ans = dp[n][targetSum]
    // 压缩到一维的情况就是dp[0]=1
    public int subSets(int[] nums, int targetSum) {
        if (targetSum < 0)
            return 0;
        int[] dp = new int[targetSum + 1];
        dp[0] = 1;
        int n = nums.length;
        //其实这里是将nums 从n->1 方向看
        for (int i = n-1; i >=0; i++) {
            for (int j = targetSum; j >=nums[i]; j--) {
                    dp[j] += dp[j-nums[i]];
            }
        }
        //完全可以 将nums 从1->n 方向看,只要将nums 的n个数都看一遍就可以
        //dp[i][j]
        dp[0] = 1;
        for (int i = 0; i <= n-1; i++) {
            for (int j = targetSum; j >=nums[i]; j--) {
                dp[j] += dp[j-nums[i]];
            }
        }

        return dp[targetSum];
    }

    public static void main(String[] args) {

    }
}
