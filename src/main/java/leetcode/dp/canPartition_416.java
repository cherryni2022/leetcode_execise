package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-12
 * https://leetcode.cn/problems/partition-equal-subset-sum/?envType=study-plan-v2&envId=top-100-liked
 * 416. 分割等和子集
 */
public class canPartition_416 {
    public boolean canPartition(int[] nums) {
        boolean ans = false;
        int len = nums.length;
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if (sum % 2 != 0) return false;
        sum = sum/2;
        //找一个子集和为 sum/2, 每个元素的取舍问题
        // dp的变量: idx, resSum
        boolean[][] dp = new boolean[len][sum+1];
        for (int i = 0; i < dp.length; i++) {
            dp[i][0] = true;
            for (int j = 1; j <= sum; j++) {
                dp[i][j] = false;
            }
        }
        if (nums[0] <= sum)
            dp[0][nums[0]] = true;
        for (int i = 1; i < dp.length; i++) {
            for (int j = 1; j <= sum; j++) {
                if (j >= nums[i])
                    dp[i][j] = dp[i-1][j] || dp[i-1][j-nums[i]];
                else
                    dp[i][j] = dp[i-1][j];
            }
        }
        System.out.println("dp[1][6]" + dp[1][6]);
        System.out.println("dp[1][1]" + dp[1][1]);
        ans = dp[len-1][sum];

        return ans;
    }

    public static void main(String[] args) {
        canPartition_416 test = new canPartition_416();
        int[] nums = {1,5,11,5};
        boolean ans = test.canPartition(nums);
        System.out.println("ans: " + ans);
    }
}
