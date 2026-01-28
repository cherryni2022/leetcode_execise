package leetcode.sort.backtracing;

import java.util.ArrayList;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-18
 * https://leetcode.cn/problems/combination-sum/?envType=study-plan-v2&envId=top-100-liked
 * 39. 组合总和
 */
public class combinationSum_39 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        if (candidates == null || candidates.length == 0) return ans;

        List<Integer> path = new ArrayList<>();
        recur(candidates, target, 0, path, ans);
        return ans;
    }

    public void recur(int[] nums, int target, int index, List<Integer> path, List<List<Integer>>
            ans) {
        if (target == 0 && index == nums.length) {
            //成功找到一个组合
            List one = new ArrayList(path);
            ans.add(one);
            return;
        }
        if (target < 0 || index >= nums.length) return;


        //不取nums[index]
        recur(nums, target, index + 1, path, ans);

        //取k次nums[index]
        int x = nums[index];
        int k = 1;
        while (target - x * k >= 0) {
            //取nums[i] k 次
            path.add(x);
            recur(nums, target-x*k, index + 1, path, ans);
            k++;
        }
        //注意回溯一定要remove
        for (int i = 0; i < k - 1; i++) {
            path.remove(path.size()-1);
        }
    }



    public static void main(String[] args) {
        combinationSum_39 test = new combinationSum_39();
        int[] nums = {2,3,6,7};
        int target = 7;

        List<List<Integer>> ans = test.combinationSum(nums, target);
        System.out.println("ans:" + ans);
    }

}
