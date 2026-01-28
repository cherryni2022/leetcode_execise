package leetcode.array;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-16
 * https://leetcode.cn/problems/maximum-subarray/?envType=study-plan-v2&envId=top-100-liked
 * 53. 最大子数组和
 */
public class maxSubArray_53 {
    /*
    * 遍历过程中 计算以每个nums[i]结尾的最大子数组和
    * */
    public int maxSubArray(int[] nums) {
        if (nums.length == 1) return nums[0];
        int maxSum = nums[0];
        int beforeMaxSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int currMaxSum = nums[i];
            if (beforeMaxSum > 0) {
                currMaxSum += beforeMaxSum;
            }
            if (currMaxSum > maxSum) {
                maxSum = currMaxSum;
            }
            beforeMaxSum = currMaxSum;
        }
        return maxSum;
    }


    public static void main(String[] args) {
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        maxSubArray_53 test = new maxSubArray_53();
        int ans = test.maxSubArray(nums);
        System.out.println("ans:" + ans);
    }
}
