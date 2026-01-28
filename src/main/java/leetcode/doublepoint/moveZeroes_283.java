package leetcode.doublepoint;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-09
 */
public class moveZeroes_283 {

    public void moveZeroes(int[] nums) {
        int n = nums.length, left = 0, right = 0;
        /*
        * 1. < l 为非零
        * 2. l ~ r-1 为0
        * 3. r~n-1 待处理
        * */
        while (right < n) {
            if (nums[right] != 0) {
                swap(nums, left, right);
                left++;
            }
            right++;
        }
    }


    //冒泡
    public void moveZeroes1(int[] nums) {
        int l = 0;
        int r = nums.length - 1;

        while (r > 0) {
            if (nums[r] == 0) r--;
            else break;
        }
        l = r - 1;
        System.out.println("l:" + l + ", r:" + r);
        while (l >= 0) {
            if (nums[l] == 0) {
                move(nums, l, r);
                l--;
                r--;
            } else {
                l--;
            }
        }
    }

    public void move(int[] nums, int l, int r) {
        System.out.println("move zero l:" + l + ", r:" + r);
        for (int i = l + 1; i <= r; i++) {
            nums[i - 1] = nums[i];
        }
        nums[r] = 0;
    }

    public void swap(int[] nums, int left, int right) {
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
    }

    public static void main(String[] args) {
        int[] nums = {0,1,0,3,12};
        moveZeroes_283 test = new moveZeroes_283();
        test.moveZeroes(nums);
    }

}
