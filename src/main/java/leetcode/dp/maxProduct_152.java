package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-11
 * https://leetcode.cn/problems/maximum-product-subarray/?envType=study-plan-v2&envId=top-100-liked
 * 152. 乘积最大子数组
 * 找连续子数组 乘积最大的
 * 输入: nums = [2,3,-2,4]
 * 输出: 6
 * 解释: 子数组 [2,3] 有最大乘积 6。
 */
public class maxProduct_152 {

    public int maxProduct(int[] nums) {
        int[] dpMin = new int[nums.length];
        int[] dpMax = new int[nums.length];
        dpMin[0] = nums[0];
        dpMax[0] = nums[0];
        /*
        * dp[i] 需要表示以第i个元素结尾的最大乘积
        * 但与加法不同不能简单通过数值大小，而要考虑当前是正还是负数
        * 如果nums[i] 是正数，则希望 dp[i-1]是正数越大越好，这样乘积更大
        * 如果nums[i] 是负数，则希望 dp[i-1]是负数越小越好
        * 如此则需要两个 变量dpMin，dpMax 分别表示以 第i个元素结尾的最小和最大乘积
        * */
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == 0) {
                dpMax[i] = 0;
                dpMin[i] = 0;
            } else if (nums[i] < 0) {
                dpMax[i] = dpMin[i-1] < 0 ? dpMin[i-1] * nums[i] : nums[i];
                dpMin[i] = dpMax[i-1] > 0 ? dpMax[i-1] * nums[i] : nums[i];
            } else {
                //dpMax[i-1] > 0 && nums[i] > 0 => dpMax[i-1] * nums[i]
                //dpMax[i-1] < 0 && nums[i] > 0 => nums[i]
                dpMax[i] = dpMax[i-1] > 0 ? dpMax[i-1] * nums[i] : nums[i];
                dpMin[i] = dpMin[i-1] < 0 ? dpMin[i-1] * nums[i] : nums[i];
            }
        }
        int maxProduct = Integer.MIN_VALUE;
        for (int i = 0; i < dpMax.length; i++) {
             if (dpMax[i] > maxProduct)
                 maxProduct = dpMax[i];
        }
        return maxProduct;
    }

    public int maxProduct1(int[] nums) {
        int length = nums.length;
        int[] maxF = new int[length];
        int[] minF = new int[length];
        System.arraycopy(nums, 0, maxF, 0, length);
        System.arraycopy(nums, 0, minF, 0, length);
        for (int i = 1; i < length; ++i) {
            maxF[i] = Math.max(maxF[i - 1] * nums[i], Math.max(nums[i], minF[i - 1] * nums[i]));
            minF[i] = Math.min(minF[i - 1] * nums[i], Math.min(nums[i], maxF[i - 1] * nums[i]));
        }
        int ans = maxF[0];
        for (int i = 1; i < length; ++i) {
            ans = Math.max(ans, maxF[i]);
        }
        return ans;
    }

    public static void main(String[] args) {

    }
}
