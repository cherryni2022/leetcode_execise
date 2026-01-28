package leetcode.sort.search;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-31
 */
public class BinarySearch {

    //数组严格单调递增 => 不存在相等的数
    //找 >=x 的最小值 => 找到一个大于等于x的值 记录下答案
    //[1,3,5,7,9] 找6
    //[1,3,5,7,9] 找10
    public int searchMinX(int[] nums, int x) {
        int left = 0;
        int right = nums.length - 1;
        //可能遍历完整个数组都没找到
        if (nums[right] < x) return -1;
        int ans = nums[right];
        while (left <= right) {
            int mid = left + (right - left)/2;
            if (nums[mid] == x) {
                ans = x;
                return ans;
            } else if (nums[mid] < x) {
                left = mid + 1;
            } else {
                //下一轮尽量逼近 找>=x 的最小值
                ans = nums[mid];
                right = mid - 1;
            }
        }

        return ans;
    }

    //数组非严格单调递增 => 即存在多个相等的数
    //找 >=x 的最小值 => 找到一个大于等于x的值 记录下答案
    //[1,3,5,6,6,6,7,8,8,9] 找6
    public int searchMinX2(int[] nums, int x) {
        int left = 0;
        int right = nums.length - 1;
        //可能遍历完整个数组都没找到
        if (nums[right] < x) return -1;
        int ans = nums[right];
        while (left <= right) {
            int mid = left + (right - left)/2;
            if (nums[mid] < x) {
                left = mid + 1;
            } else {
                //nums[mid] >= x 继续往左找, 记录答案
                //有多个相等的数,需要找最左即index最小的
                ans = nums[mid];
                right = mid - 1;
            }
        }
        return ans;
    }

    //数组严格单调递增 => 不存在相等的数
    // 找 <=x 的最大值 => 找到一个小于等于x的值 记录下答案
    public int searchMaxX(int[] nums, int x) {
        int left = 0;
        int right = nums.length - 1;
        //可能遍历完整个数组都没找到
        if (x < nums[left]) return -1;

        int ans = nums[left];
        while (left <= right) {
            int mid = left + (right - left)/2;
            if (nums[mid] == x) {
                ans = x;
                return ans;
            } else if (nums[mid] < x) {
                //下一轮尽量逼近 找<=x 的最大值
                ans = nums[mid];
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    //数组非严格单调递增 => 不存在相等的数
    // 找 <=x 的最大值 => 找到一个小于等于x的值 记录下答案
    // [1,1,2,2,2,4,5,6,6,6,6,8,9,11,15] 找6
    public int searchMaxX2(int[] nums, int x) {
        int left = 0;
        int right = nums.length - 1;
        //可能遍历完整个数组都没找到
        if (x < nums[left]) return -1;

        int ans = nums[left];
        while (left <= right) {
            int mid = left + (right - left)/2;
            if (nums[mid] <= x) {
                //下一轮尽量逼近 找<=x 的最大值
                //有多个相等的数,需要找最右即index最大的
                ans = nums[mid];
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    //找 >=x 的最小值 即x的后继
    public int searchSuccessor(int[] nums, int x) {
        int l = 0;
        int r = nums.length - 1;
        while (l < r)
        {
            //mid = (l + (r - l) / 2);
            int mid = (l + r) >> 1;
            if (nums[mid] >= x) r = mid;
            else l = mid + 1;
        }
        return nums[l];
    }

    //找 <=x 的最大值 即x的前驱
    public int searchPrecursor(int[] nums, int x) {
        int l = 0;
        int r = nums.length - 1;
        while (l < r)
        {
            //mid = (l + (r - l) / 2);
            int mid = (l + r + 1) >> 1;
            if (nums[mid] <= x) l = mid;
            else r = mid - 1;
        }
        return nums[l];
    }

    static int binarySearchEqual(int[] nums, int start, int end, int find_value, boolean lower) {
        int left = start;
        int right = end;
        int mid = 0;
        int find_index = -1;
        //int find_a_value = 3000;
        while (left <= right) {
            mid = left + (right - left) / 2;
            if (nums[mid] == find_value) {
                find_index = mid;
                //下限继续找左区间, 上限继续找右区间
                if (lower) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else if (nums[mid] > find_value) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return find_index;
    }

    static void test_binarySearchEqual() {
        int[] nums = {2,2,2,2,3,6,6,6,8,8,8,8,8,10};
        int ret1 = binarySearchEqual(nums, 0, nums.length - 1, 1, true);
        System.out.println("find 1:" + ret1);

        int ret2 = binarySearchEqual(nums, 0, nums.length - 1, 2, true);
        int ret3 = binarySearchEqual(nums, 0, nums.length - 1, 2, false);
        System.out.println("find 2 lower:" + ret2);
        System.out.println("find 2 upper:" + ret3);

        int ret4 = binarySearchEqual(nums, 0, nums.length - 1, 7, true);
        int ret5 = binarySearchEqual(nums, 0, nums.length - 1, 7, false);
        System.out.println("find 7 lower:" + ret4);
        System.out.println("find 7 upper:" + ret5);

        int ret10 = binarySearchEqual(nums, 0, nums.length - 1, 8, true);
        int ret11 = binarySearchEqual(nums, 0, nums.length - 1, 8, false);
        System.out.println("find 8 lower:" + ret10);
        System.out.println("find 8 upper:" + ret11);

        int ret6 = binarySearchEqual(nums, 0, nums.length - 1, 10, true);
        int ret7 = binarySearchEqual(nums, 0, nums.length - 1, 10, false);
        System.out.println("find 10 lower:" + ret6);
        System.out.println("find 10 upper:" + ret7);

        int ret8 = binarySearchEqual(nums, 0, nums.length - 1, 12, true);
        int ret9 = binarySearchEqual(nums, 0, nums.length - 1, 12, false);
        System.out.println("find 12 lower:" + ret8);
        System.out.println("find 12 upper:" + ret9);
    }

    //二分搜索找大于等于find_value的最小index, 没有满足条件的返回-1
    static int binarySearchLower(int[] nums, int left, int right, int find_value) {
        if (nums[left] >= find_value) return left;
        if (nums[right] < find_value) return -1;
        //如果rows[end].b < find_value 即没有满足条件的返回值
        int find_index = -1;
        while (left <= right) {
            int mid = left + (right - left)/2;
            if (nums[mid] < find_value) {
                left = mid + 1;
            } else {
                //mid_row.b >= value 继续往左找, 记录答案
                //有多个相等的数,需要找最左即index最小的
                find_index = mid;
                right = mid - 1;
            }
        }
        return find_index;
    }

    static void test_binarySearchLower() {
        int[] nums = {2,2,2,2,3,6,6,6,8,8,8,8,8,10};
        int ret1 = binarySearchLower(nums, 0, nums.length - 1, 1);
        System.out.println("find 1 lower:" + ret1);

        int ret2 = binarySearchLower(nums, 0, nums.length - 1, 2);
        System.out.println("find 2 lower:" + ret2);

        int ret3 = binarySearchLower(nums, 0, nums.length - 1, 7);
        System.out.println("find 7 lower:" + ret3);

        int ret4 = binarySearchLower(nums, 0, nums.length - 1, 8);
        System.out.println("find 8 lower:" + ret4);

        int ret5 = binarySearchLower(nums, 0, nums.length - 1, 12);
        System.out.println("find 12 lower:" + ret5);



        int ret6 = binarySearchUpper(nums, 0, nums.length - 1, 2);
        System.out.println("find 2 upper:" + ret6);

        int ret7 = binarySearchUpper(nums, 0, nums.length - 1, 7);
        System.out.println("find 7 upper:" + ret7);

        int ret8 = binarySearchUpper(nums, 0, nums.length - 1, 8);
        System.out.println("find 8 upper:" + ret8);

        int ret9 = binarySearchUpper(nums, 0, nums.length - 1, 12);
        System.out.println("find 12 upper:" + ret9);

        int ret10 = binarySearchUpper(nums, 0, nums.length - 1, 10);
        System.out.println("find 10 upper:" + ret10);
    }

    //二分搜索找小于find_value的最大index, 没有满足条件的返回-1
    static int binarySearchUpper(int[] nums, int left, int right, int find_value) {

        if (nums[right] < find_value) return right;
        if (nums[left] >= find_value) return -1;
        //如果rows[start].b >= find_value, 即找不到满足条件的
        int find_index = -1;
        while (left <= right) {
            int mid = left + (right - left)/2;

            if (nums[mid] < find_value) {
                find_index = mid;
                left = mid + 1;
            } else {
                //mid_row.b >= value 继续往左找, 记录答案
                //有多个相等的数,需要找最左即index最小的
                right = mid - 1;
            }
        }
        return find_index;
    }

    public static void main(String[] args) {
        test_binarySearchLower();
    }
}
