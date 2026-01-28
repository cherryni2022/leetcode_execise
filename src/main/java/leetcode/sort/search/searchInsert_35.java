package leetcode.sort.search;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-12
 * https://leetcode.cn/problems/search-insert-position/?envType=study-plan-v2&envId=top-100-liked
 * 35. 搜索插入位置
 */
public class searchInsert_35 {

    public int searchInsert(int[] nums, int target) {
        int ans = 0;
        int l = 0;
        int r = nums.length - 1;
        while (l <= r) {
            //int mid = l + (r - l) >> 1;
            //int mid = (l + r)/2;
            int mid = l + (r-l)/2;
            System.out.println("mid: " + mid + ", nums[mid]:" + nums[mid] + ",target:" + target);

            if (nums[mid] == target) {
                ans = mid;
                System.out.println("find ans:" + ans);
                break;
            } else if (nums[mid] < target) {
                l = mid + 1;
                System.out.println("nums[mid] < target next l:" + l);
            } else {
                r = mid - 1;
                System.out.println("nums[mid] > target next r:" + r);
            }
        }
        if (l > r) {
            ans = r + 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        searchInsert_35 test = new searchInsert_35();
        int[] nums = {1,3,5,6};
        //5,2,7
        int target = 7;
        int ans = test.searchInsert(nums, target);
        System.out.println("ans:" + ans);
    }

}
