package leetcode.array;

import java.util.HashMap;
import java.util.HashSet;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-09
 * https://leetcode.cn/problems/two-sum/?envType=study-plan-v2&envId=top-100-liked
 * simple
 */
public class twoSum_01 {

    public int[] twoSum(int[] nums, int target) {
        int[] ans = new int[2];
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            for (int j = i+1; j < len; j++) {
                if (nums[i] + nums[j] == target) {
                    ans[0] = i;
                    ans[1] = j;
                    return ans;
                }
            }
        }
        return ans;
    }

    public int[] twoSum1(int[] nums, int target) {
        int[] ans = new int[2];
        int len = nums.length;
        //<num, index>
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < len; i++) {
            map.put(nums[i], i);
        }
        for (int i = 0; i < len; i++) {
            if (map.containsKey(target - nums[i]) && i != map.get(target - nums[i])) {
                ans[0] = i;
                ans[1] = map.get(target - nums[i]);
                return ans;
            }
        }
        return ans;
    }
}
