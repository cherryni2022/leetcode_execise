package leetcode.doublepoint;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-21
 * https://leetcode.cn/problems/minimum-size-subarray-sum/
 * 209. 长度最小的子数组
 */
public class minSubArrayLen_209 {

    public int minSubArrayLen(int target, int[] nums) {
        int minLen = Integer.MAX_VALUE;
        int sum = 0;
        int n = nums.length;
        int start = 0, end = 0;
        for (start = 0, end = 0; end < n; end++) {
            sum += nums[end];
            while (sum - nums[start] >= target) {
                sum -= nums[start++];
            }
            if (sum >= target) {
                minLen = Math.min(minLen, end - start + 1);
            }
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }


}
