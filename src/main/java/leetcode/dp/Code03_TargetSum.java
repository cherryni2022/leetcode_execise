package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-03-21
 * 目标和
 * 给你一个非负整数数组 nums 和一个整数 target 。
 * 向数组中的每个整数前添加 '+' 或 '-' ，然后串联起所有整数
 * 可以构造一个表达式
 * 例如nums=[2, 1]，可以在2之前添加'+' ，在1之前添加'-'
 * 然后串联起来得到表达式 "+2-1" 。
 * 返回可以通过上述方法构造的，运算结果等于 target 的不同表达式的数目
 * 测试链接 : https://leetcode.cn/problems/target-sum/
 */
public class Code03_TargetSum {
    // 普通尝试，暴力递归版
    public static int findTargetSumWays1(int[] nums, int target) {
        return f1(nums, target, 0, 0);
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

    //由于求解累加和sum过程中可能为负, dp[][]不好处理
    //思路一:用map<i,<sum, >> 记录
    //思路二:平移 dp[i][j] = dp[i][j+s] s = sum(nums)
    //思路三:转化成01背包
    public static int f2(int[] nums, int target) {

        return 0;
    }
}
