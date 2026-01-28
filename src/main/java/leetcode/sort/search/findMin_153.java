package leetcode.sort.search;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-02-28
 * https://leetcode.cn/problems/find-minimum-in-rotated-sorted-array/?envType=study-plan-v2&envId=top-100-liked
 * 153. 寻找旋转排序数组中的最小值
 * 已知一个长度为 n 的数组，预先按照升序排列，经由 1 到 n 次 旋转 后，得到输入数组。例如，原数组 nums = [0,1,2,4,5,6,7] 在变化后可能得到：
 * 若旋转 4 次，则可以得到 [4,5,6,7,0,1,2]
 * 若旋转 7 次，则可以得到 [0,1,2,4,5,6,7]
 * 注意，数组 [a[0], a[1], a[2], ..., a[n-1]] 旋转一次 的结果为数组 [a[n-1], a[0], a[1], a[2], ..., a[n-2]] 。
 *
 * 给你一个元素值 互不相同 的数组 nums ，它原来是一个升序排列的数组，并按上述情形进行了多次旋转。请你找出并返回数组中的 最小元素
 */
public class findMin_153 {

    public int findMin(int[] nums) {
        int n = nums.length;
        if (n == 0) return -1;
        if (n == 1) return nums[0];

        int l = 0, r = n - 1;
        int minX = nums[0];
        while (l <= r) {
            if (nums[l] <= nums[r]) {
                //l~r整体有序
                if (nums[l] < minX)
                    minX = nums[l];
                System.out.println("l:" + l + ", r:" + r + ", 整体有序, minX:" + minX);
                return minX;
            }
            int mid = (l + r)/2;
            if (nums[0] <= nums[mid]) {
                //前半部分有序且较大
                if (nums[l] < minX)
                    minX = nums[l];
                System.out.println("l:" + l + ", r:" + r + ", mid:" + mid + ", nums[mid]:" +
                        nums[mid] + ", 前半部分有序, l = mid + 1, minX:" + minX);
                l = mid + 1;
            } else {
                //后半部分有序且较小
                if (nums[mid] < minX)
                    minX = nums[mid];
                System.out.println("l:" + l + ", r:" + r + ", mid:" + mid + ", nums[mid]:" +
                        nums[mid] + ", 后半部分有序, r = mid - 1, minX:" + minX);
                r = mid - 1;
            }
        }
        return minX;
    }

    public static void main(String[] args) {
        findMin_153 test = new findMin_153();
        int[] nums = {7,8,1,2,3,4,5};
        int min = test.findMin(nums);
        System.out.println("min:" + min);
    }
}
