package leetcode.sort.backtracing;

import java.util.ArrayList;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-17
 * https://leetcode.cn/problems/subsets/?envType=study-plan-v2&envId=top-100-liked
 */
public class subsets_78 {


    /*
    * 枚举所有情况 0/1 序列分别表示某个数在或不在集合中
    * */
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        int n = nums.length;
        for (int mask = 0; mask < (1 << n); ++mask) {
            path.clear();
            for (int i = 0; i < n; ++i) {
                if ((mask & (1 << i)) != 0) {
                    path.add(nums[i]);
                }
            }
            ans.add(new ArrayList<Integer>(path));
        }
        return ans;
    }

    public List<List<Integer>> subsets_recur(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        recur(nums, 0, path, ans);
        return ans;
    }


    public void recur(int[] nums, int index, List<Integer> path,
            List<List<Integer>> ans) {

        if (index >= nums.length) {
            //结算一个子集
            List<Integer> onePath = new ArrayList<>(path);
            ans.add(onePath);
            return;
        }

        //加nums[index]
        path.add(nums[index]);
        recur(nums, index + 1, path, ans);

        path.remove(path.size()-1);
        //不加nums[index]
        recur(nums, index + 1, path, ans);
    }

    public static void main(String[] args) {
        subsets_78 test = new subsets_78();
        int[] nums = {1,2,3};
        List<List<Integer>> ans = test.subsets(nums);
        System.out.println("ans size:" + ans.size());
        for (List<Integer> one : ans) {
            System.out.print("one subset {");
            for (int x : one) {
                System.out.print(x + ",");
            }
            System.out.println("}");
        }
        System.out.println("ans size:" + ans.size());

    }

}
