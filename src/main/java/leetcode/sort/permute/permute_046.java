package leetcode.sort.permute;

import java.util.ArrayList;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-14
 */
public class permute_046 {

    /*
    * 输入：nums = [1,2,3]
    * 输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
    * 是否有重复数字?
    * done 测试中好像未检测有重复数字的case
    * */
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> results = new ArrayList<>();
        recur(nums, 0, results);
        return results;
    }

    public static void recur(int[] nums, int levelIndex, List<List<Integer>> results) {
        //System.out.println("nums:" + forPrint(nums) + ", levelIndex:" + levelIndex);
        if (levelIndex >= nums.length) {
            List<Integer> one = new ArrayList<>();
            for (int num : nums) {
                one.add(num);
            }
            results.add(one);
            return;
        }

        for (int i = levelIndex; i < nums.length; i++) {
            swap(nums, levelIndex, i);
            recur(nums,levelIndex+1, results);
            swap(nums, i, levelIndex);
        }

    }

    //交换 x,y 位置的数
    public static void swap(int[] nums, int x, int y) {
        int tmp = nums[x];
        nums[x] = nums[y];
        nums[y] = tmp;
    }

    public static String forPrint(int[] nums) {
        StringBuffer sb = new StringBuffer();
        for (int num : nums) {
            sb.append(num).append(",");
        }
        return sb.deleteCharAt(sb.length()-1).toString();
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3};
        List<List<Integer>> result = permute(nums);
        for (List<Integer> one : result) {
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < one.size(); i++) {
                sb.append(one.get(i)).append(",");
            }
            System.out.println(sb.toString());
        }

    }
}
