package leetcode.sort.permute;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-02-25
 */
public class nextPermute_31 {

    public void nextPermutation(int[] nums) {
        int i = nums.length - 2;
        while (i >=0 && nums[i] >= nums[i+1]) {
            i--;
        }
        //此时找到从右向左 第一个 num[i]<nums[i+1]的数
        if (i >=0) {
            int j = nums.length - 1;
            while (j > i && nums[i] >= nums[j]) {
                j--;
            }
            swap(nums, i, j);

        }
        reverse(nums, i+1);
    }

    public void swap(int[] nums, int x, int y) {
        if (x != y) {
            int tmp = nums[x];
            nums[x] = nums[y];
            nums[y] = tmp;
        }
        // 或者采用位运算
        /*if (x != y) {
            nums[x] = nums[x] ^ nums[y];
            nums[y] = nums[x] ^ nums[y];
            nums[x] = nums[x] ^ nums[y];
        }*/
    }

    public void reverse(int[] nums, int start) {
        int left = start, right = nums.length - 1;
        while (left < right) {
            swap(nums, left, right);
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3};
        nextPermute_31 test = new nextPermute_31();
        test.nextPermutation(nums);

    }
}
