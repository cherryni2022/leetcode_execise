package leetcode.doublepoint;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-12-19
 * https://leetcode.cn/problems/sort-array-by-parity-ii/
 * 922. 按奇偶排序数组 II
 *
 * 给定一个非负整数数组 nums，  nums 中一半整数是 奇数 ，一半整数是 偶数 。
 *
 * 对数组进行排序，以便当 nums[i] 为奇数时，i 也是 奇数 ；当 nums[i] 为偶数时， i 也是 偶数 。
 *
 * 你可以返回 任何满足上述条件的数组作为答案 。
 *
 * 奇数放在奇数i 位置上
 * 偶数放在偶数j 位置上
 *
 * 输入：nums = [4,2,5,7]
 * 输出：[4,5,2,7]
 * 解释：[4,7,2,5]，[2,5,4,7]，[2,7,4,5] 也会被接受。
 */
public class sortArrayByParityII_922 {

    //思路:总看n-1位置的数,是奇数往奇数odd位置"发货"交换,是偶数就往偶数even位置交换
    public int[] sortArrayByParityII(int[] nums) {
        int n = nums.length;
        //偶数指针
        int even = 0;
        //奇数指针
        int odd = 1;
        //还可以简单优化下,当odd当前是奇数时继续odd+2,even同理
        while (even < n && odd < n) {
           if ((nums[n-1] & 1) == 1) {
               //最后一个数时奇数
               //交换odd和n-1的数,odd+2
               swap(nums, odd, n-1);
               odd += 2;
           } else {
               //最后一个数时偶数
               //交换even和n-1的数,even+2
               swap(nums, even, n-1);
               even += 2;
           }
        }

        return nums;
    }

    //思路: odd和even 位置的数比较如果是错的就交换
    public int[] sortArrayByParityII2(int[] nums) {
        int n = nums.length;
        int even = 0; //偶数
        int odd = 1; //奇数
        while (even < n && odd < n) {
            if ((nums[even] & 1) == 0) {
                //偶数的位置 放的偶数 往前
                even += 2;
            }
            if ((nums[odd] & 1) == 1) {
                //奇数的位置 放的奇数 往前
                odd += 2;
            }
            if ((nums[even] & 1) == 1 && (nums[odd] & 1) == 0) {
                //交换
                swap(nums, even, odd);
                even += 2;
                odd += 2;
            }
        }
        return nums;
    }

    public void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
