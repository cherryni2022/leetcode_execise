package leetcode.sort.search;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-12
 * https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/?envType=study-plan-v2&envId=top-100-liked
 * 34. 在排序数组中查找元素的第一个和最后一个位置
 * 输入：nums = [5,7,7,8,8,10], target = 8
 * 输出：[3,4]
 */
public class searchRange_34 {

    public int[] searchRange(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        return find(nums, l, r, target);
    }

    public int[] searchRange1(int[] nums, int target) {
        int[] ans = new int[2];
        ans[0] = -1;
        ans[1] = -1;
        int lowerBound = findLowerBound(nums, target);
        int upperBound = findUpperBound(nums, target);
        if (lowerBound != -1) ans[0] = lowerBound;
        if (upperBound != -1) ans[1] = upperBound;
        return ans;
    }

    //官方
    public int binarySearch(int[] nums, int target, boolean lower) {
        int left = 0, right = nums.length - 1, ans = nums.length;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (nums[mid] > target || (lower && nums[mid] >= target)) {
                right = mid - 1;
                ans = mid;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }

    public int findLowerBound(int[] nums, int target) {
        int left = 0, right = nums.length - 1, ans = -1;
        while (left <= right) {
            int mid = (left + right) / 2;
            //nums[mid] == target 或 > target, 都需要找左边
            if (nums[mid] == target) {
                ans = mid;
                right = mid - 1;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                //nums[mid] < target 找右边
                left = mid + 1;
            }
        }
        return ans;
    }

    public int findUpperBound(int[] nums, int target) {
        int left = 0, right = nums.length - 1, ans = -1;
        while (left <= right) {
            int mid = (left + right) / 2;
            //nums[mid] == target 或 > target, 都需要找右边
            if (nums[mid] == target) {
                ans = mid;
                left = mid + 1;
            } else if (nums[mid] < target) {
                //nums[mid] < target 找右边
                left = mid + 1;
            } else {
                //target < nums[mid] 找左边
                right = mid - 1;
            }
        }
        return ans;
    }



    //递归方式
    public int[] find(int[] nums, int lower, int upper, int target) {
        int[] ans = new int[2];
        ans[0] = -1;
        ans[1] = -1;
        System.out.println("find lower:" + lower + ", upper:" + upper);
        if (lower <= upper) {
            int mid = (lower + upper)/2;
            System.out.println("find lower:" + lower + ", upper:" + upper + ", mid:" + mid);
            if (nums[mid] == target) {
                ans[0] = mid;
                ans[1] = mid;
                System.out.println("find nums[mid]==target:" + mid + ":" + nums[mid]);
            }
            int[] leftRes = {-1, -1};
            if (lower <= mid - 1) {
                leftRes = find(nums, lower, mid - 1, target);
            }
            int[] rightRes = {-1, -1};
            if (mid+1 <= upper)
                rightRes = find(nums, mid + 1, upper, target);

            if (leftRes[0] != -1) {
                ans[0]= leftRes[0];
            }
            if (ans[0] == -1) {
                ans[0] = rightRes[0];
            }
            if (rightRes[1] != -1) {
                ans[1] = rightRes[1];
            }
            if (ans[1] == -1) {
                ans[1] = leftRes[1];
            }
        }
        System.out.println("find lower:" + lower + ", upper:" + upper + ",ans:"+ans[0] + "," +
                ans[1]);
        return ans;
    }

    public static void main(String[] args) {
        searchRange_34 test = new searchRange_34();
        //int[] nums = {5,7,7,8,8,10};
        //int[] nums = {5,7,7,8,8,8,8,10};
        //int target = 7;
        int[] nums = {1,2,3};
        int target = 1;
        int[] ans = test.searchRange(nums, target);
        System.out.println("ans:" + ans[0] + "," + ans[1]);
    }

}
