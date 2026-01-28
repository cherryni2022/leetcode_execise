package leetcode.array;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-20
 */
public class SubarraySum_560 {

    public int subarraySum(int[] nums, int k) {
        int len = nums.length;
        int l = 0, r = 0;
        int currSum = 0;
        int res = 0;
        currSum += nums[0];
        while (r < len) {
            if (currSum == k) {
                res++;
                l++;
                r++;
            } else if (currSum > k) {
                currSum -= nums[l];
                l++;
            } else {
                r++;
                currSum += nums[r];
            }
        }
        return res;
    }

    public static void main(String[] args) {

    }
}
