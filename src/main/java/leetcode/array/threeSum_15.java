package leetcode.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-21
 * https://leetcode.cn/problems/3sum/description/?envType=study-plan-v2&envId=top-100-liked
 */
public class threeSum_15 {
    /*
    * 数组nums中三数之和=0 的所有case
    * 输入：nums = [-1,0,1,2,-1,-4]
    * 输出：[[-1,-1,2],[-1,0,1]]
    * 思路:
    * 1、先排序 比如 -4, -1, -1, 0, 1, 2
    * */
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        if (nums.length < 3) {
            return ans;
        }

        Arrays.sort(nums);
        int l = 0;
        int r = nums.length - 1;
        while (l < r) {
            int tmp = -(nums[l] + nums[r]);
            //判断nums中是否存在数值tmp,但有个问题tmp存在但等于nums[l]或nums[r]


        }

        return ans;
    }
}
