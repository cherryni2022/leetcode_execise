package leetcode.sort.search;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-31
 * https://leetcode.cn/problems/search-in-rotated-sorted-array/
 * 33. 搜索旋转排序数组
 * 升序数组 nums 在预先未知的某个下标 k（0 <= k < nums.length）上进行了 旋转
 * [0,1,2,4,5,6,7] 在下标 3 处经旋转后可能变为 [4,5,6,7,0,1,2]
 */
public class search_33 {

    public int search(int[] nums, int target) {
        int n = nums.length;
        if (n == 0) return -1;
        if (n == 1) {
            return nums[0] == target ? 0:-1;
        }
        int l = 0, r = n -1;
        while (l <= r) {
            int mid = (l+r)/2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[0] <= nums[mid]) {
                //分割点在右半部分,此时前半部分有序
                if (nums[0] <= target && target < nums[mid]) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else {
                //此时后半部分有序
                if (target > nums[mid] && target <= nums[r]) {
                    l = mid + 1;
                } else {
                    r = mid -1;
                }
            }
        }
        return -1;
    }

    public int search1(int[] nums, int target) {
        int ans = 0;
        //假设划分点k 则 k左边的元素l 0~k num[0] < nums[l]
        // 右边的元素r k+1~n-1 num[r] < num[n-1] < num[0]
        if (nums.length == 0) return -1;
        //先找到分界点k, 分界的数是nums[0], 前半部分>=nums[0], 后半部分<nums[0]
        //所以以nums[0] 作为比较数
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int mid = (l + r + 1) >> 1;
            if (nums[mid] >= nums[0]) l = mid;
            else r = mid - 1;
        }

        if (target >= nums[0]) l = 0;
        else {
            l = r + 1;
            r = nums.length - 1;
        }
        //在正确的分界区间找target
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] >= target) r = mid;
            else l = mid + 1;
        }
        if (nums[r] == target) return r;
        return -1;
    }

    public static void main(String[] args) {
        int l = 0;
        int r = 2;
        int mid = (l + r + 1) >> 1;
        System.out.println("mid:" + mid);
        l = 1;
        mid = (l + r + 1) >> 1;
        System.out.println("mid:" + mid);
    }
}
