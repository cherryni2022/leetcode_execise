package leetcode.movewindow;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-01-05
 * https://leetcode.cn/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/description/
 * 1438. 绝对差不超过限制的最长连续子数组
 * 给你一个整数数组 nums ，和一个表示限制的整数 limit，请你返回最长连续子数组的长度，该子数组中的任意两个元素之间的绝对差必须小于或者等于 limit 。
 *
 * 如果不存在满足条件的子数组，则返回 0 。
 *
 *
 *
 * 示例 1：
 *
 * 输入：nums = [8,2,4,7], limit = 4
 * 输出：2
 * 解释：所有子数组如下：
 * [8] 最大绝对差 |8-8| = 0 <= 4.
 * [8,2] 最大绝对差 |8-2| = 6 > 4.
 * [8,2,4] 最大绝对差 |8-2| = 6 > 4.
 * [8,2,4,7] 最大绝对差 |8-2| = 6 > 4.
 * [2] 最大绝对差 |2-2| = 0 <= 4.
 * [2,4] 最大绝对差 |2-4| = 2 <= 4.
 * [2,4,7] 最大绝对差 |2-7| = 5 > 4.
 * [4] 最大绝对差 |4-4| = 0 <= 4.
 * [4,7] 最大绝对差 |4-7| = 3 <= 4.
 * [7] 最大绝对差 |7-7| = 0 <= 4.
 * 因此，满足题意的最长子数组的长度为 2
 */
public class LongestSubarrayAbsoluteLimit_1438 {

    public static int MAXN = 100001;
    public static int maxh = 0, maxt = 0;
    public static int minh = 0, mint = 0;
    public static int[] maxDeque = new int[MAXN];
    public static int[] minDeque = new int[MAXN];

    public int longestSubarray(int[] nums, int limit) {
        int ans = 0;
        int len = nums.length;
        maxh = maxt = minh = mint = 0;
        int l = 0, r = 0;
        //对于每个l, r尽量往右扩, 窗口的r扩不动了
        // l往右缩小窗口, 再看r尽量扩
        while (l < len) {
            //[l,r) r总是下一个要加入窗口的数
            while (r < len && isOk(nums, nums[r],
                    limit)) {
                //窗口[l,r]达标即<=limit
                push(nums, r);
                r++;
            }
            //[l,r) 达标的窗口, 结算长度
            ans = Math.max(ans, r - l);
            pop(nums, l);
            l++;
        }
        return ans;
    }

    //check r=index 窗口能不能往右扩
    public boolean isOk(int[] nums,
            int number, int limit) {
        int max = maxh < maxt ? Math.max(nums[maxDeque[maxh]], number) : number;
        int min = minh < mint ? Math.min(nums[minDeque[minh]], number) : number;
        return max - min <= limit;
    }

    public void push(int[] nums, int r) {
        while (maxh < maxt && nums[maxDeque[maxt - 1]] <= nums[r]) {
            maxt--;
        }
        maxDeque[maxt++] = r;

        while (minh < mint && nums[minDeque[mint - 1]] >= nums[r]) {
            mint--;
        }
        minDeque[mint++] = r;
    }

    public void pop(int[] nums, int l) {
        if (maxh < maxt && maxDeque[maxh] == l) {
            maxh++;
        }

        if (minh < mint && minDeque[minh] == l) {
            minh++;
        }
    }
}
