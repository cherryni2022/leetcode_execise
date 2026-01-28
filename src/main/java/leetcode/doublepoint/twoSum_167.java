package leetcode.doublepoint;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-10-21
 * https://leetcode.cn/problems/two-sum-ii-input-array-is-sorted/description/?envType=study-plan-v2
 * 167. 两数之和 II - 输入有序数组
 * 给你一个下标从 1 开始的整数数组 numbers ，该数组已按 非递减顺序排列  ，请你从数组中找出满足相加之和等于目标数 target 的两个数。如果设这两个数分别是 numbers[index1] 和 numbers[index2] ，则 1 <= index1 < index2 <= numbers.length 。
 *
 * 以长度为 2 的整数数组 [index1, index2] 的形式返回这两个整数的下标 index1 和 index2。
 *
 * 你可以假设每个输入 只对应唯一的答案 ，而且你 不可以 重复使用相同的元素。
 *
 * 你所设计的解决方案必须只使用常量级的额外空间。
 *
 */
public class twoSum_167 {
    public int[] twoSum(int[] numbers, int target) {
        int[] ans = new int[2];
        int len = numbers.length;
        int i = 0;
        int j = len - 1;
        while (i < j) {
            if (numbers[i] + numbers[j] == target) {
                ans[0] = i+1;
                ans[1] = j+1;
                break;
            } else if (numbers[i] + numbers[j] > target) {
                j--;
            } else {
                i++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        twoSum_167 test = new twoSum_167();
        int[] numbers = {2,7,11,15};
        int target = 9;

        //int[] numbers = {-1, -1,0};
        //int target = -1;
        int[] ans = test.twoSum(numbers, target);
        System.out.println("ans:" + ans[0] + "," + ans[1]);
    }
}
