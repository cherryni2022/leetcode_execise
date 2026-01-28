package leetcode.recur;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-02-26
 *
 * // 给你一个整数数组 nums ，其中可能包含重复元素，请你返回该数组所有可能的组合
 * // 答案 不能 包含重复的组合。返回的答案中，组合可以按 任意顺序 排列
 * // 注意其实要求返回的不是子集，因为子集一定是不包含相同元素的，要返回的其实是不重复的组合
 * // 比如输入：nums = [1,2,2]
 * // 输出：[[],[1],[1,2],[1,2,2],[2],[2,2]]
 * // 测试链接 : https://leetcode.cn/problems/subsets-ii/
 * 90. 子集 II
 */
public class Code02_Combinations {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        //不重复的组合
        //每个数 可以取 0,1,2~m 个去组合
        Arrays.sort(nums);
        int[] path = new int[nums.length];
        f(nums, 0, path, 0, ans);
        return ans;
    }

    public void f(int[] nums, int i, int[] path, int size, List<List<Integer>> ans) {
        if (i == nums.length) {
            List<Integer> one = new ArrayList<>();
            for (int j = 0; j < size; j++) {
                one.add(path[j]);
            }
            ans.add(one);
        } else {
            // 下一组的第一个数的位置
            int j = i+1;
            while (j < nums.length && nums[j] == nums[i]) {
                j++;
            }
            // 当前数x，要0个
            f(nums, j, path, size, ans);
            // 当前数x，要1个、要2个、要3个...都尝试
            for (; i < j; i++) {
                path[size++] = nums[i];
                f(nums, j, path, size, ans);
            }
        }
    }

    public static void main(String[] args) {
        Code02_Combinations test = new Code02_Combinations();
        int[] nums = {1,1,2,2,3,5,5,5,3,2,1};
        test.subsetsWithDup(nums);
    }
}
