package leetcode.sort.quick;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-02-26
 * https://leetcode.cn/problems/sort-colors/?envType=study-plan-v2&envId=top-100-liked
 * 75. 颜色分类
 */
public class sortColors_75 {

    public void sortColors(int[] nums) {
        int len = nums.length;
        int x = 0;
        int y = nums.length - 1;
        int i = 0;
        while (i < y) {
            if (nums[i] == 0) {
                swap(nums, x, i);
                i++;
                x++;
            } else if (nums[i] == 2) {
                swap(nums, y, i);
                y--;
            } else {
                i++;
            }
            for (int j = 0; j < nums.length; j++) {
                System.out.print("," + nums[j]);
            }
            System.out.println();
        }
        for (i = 0; i < nums.length; i++) {
            System.out.print("," + nums[i]);
        }
    }

    public void swap(int[] nums, int a, int b) {
        if (a != b) {
            int tmp = nums[a];
            nums[a] = nums[b];
            nums[b] = tmp;
        }
    }

    public static void main(String[] args) {
        sortColors_75 test = new sortColors_75();
        int[] nums = {2,0,2,1,1,0};
        test.sortColors(nums);

    }
}
