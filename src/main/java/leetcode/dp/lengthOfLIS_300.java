package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-21
 * https://leetcode.cn/problems/longest-increasing-subsequence/?envType=study-plan-v2&envId=top-100-liked
 */
public class lengthOfLIS_300 {
    /*
    * 子序列 [3,6,2,7] 是数组 [0,3,1,6,2,2,7] 的子序列
    * 递增
    * 最长
    *
    * */
    public int lengthOfLIS(int[] nums) {

        //记录以nums[i] 结尾的递增子序列最长
        int[] dp = new int[nums.length];
        //记录长度在k的递增子序列最后一个数的最小值, 即同样是2长度的递增子序列, 但找lastV 最小的
        // 这样后面的value 更容易扩充进来
        int[] minEnds = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            dp[i] = 1;
            minEnds[i] = Integer.MIN_VALUE;
        }
        //minEnds[1] 即长度1的子序列lastV的最小值
        minEnds[1] = nums[0];
        int maxLen = 1;
        int index = 1;
        while (index < nums.length) {
            //比最长子序列lastV 大, 则可以扩充最长子序列
            if (minEnds[maxLen] < nums[index]) {
                maxLen++;
                minEnds[maxLen] = nums[index];
                dp[index] = maxLen;
            } else {
                //在minEnds中找小于nums[index]的最大值
                //更新lenMin
                for (int j = maxLen-1; j >= 0; j--) {
                    if (minEnds[j] < nums[index]) {
                        dp[index] = j + 1;
                        if (nums[index] < minEnds[j+1]) {
                            minEnds[j+1] = nums[index];
                        }
                        break;
                    }
                }

            }
            index++;
        }
        return maxLen;
    }

    //一个变种题
    /*
    * 数组nums [1,3,5,7,9,11,21]
    * 找一个递增的子序列, 每个数 >= 它之前的数之和
    * [1,3,5,9,21]
    * */
    public int lengthOfLIS2(int[] nums) {
        if (nums == null || nums.length == 0) return -1;
        //其实dp可以不用:记录以nums[i] 结尾的递增子序列最长
        int[] dp = new int[nums.length];
        //长度为i的子序列 和最小的值
        int[] ends = new int[nums.length + 1];
        int maxLen = 1;
        //遍历nums, 每次在ends中搜索 ends[k] <= nums[i]
        dp[0] = 1;
        ends[0] = 0;
        ends[1] = nums[0];
        int endsSize = 2;
        for (int i = 1; i < nums.length; i++) {
            //典型二分搜索的代码, 在ends中 搜索ends[k] <= x(nums[i])的最大k值

            int left = 0;
            int right = endsSize - 1;
            int find = 0;
            while (left <= right) {
                int mid = left + (right - left)/2;
                if (ends[mid] <= nums[i]) {
                    find = mid;
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            if (find == endsSize - 1) {
                //最长序列 可扩充
                ends[endsSize] = ends[endsSize-1] + nums[i];
                endsSize++;
            } else {
                //不能扩充最大长度, check 是否更新ends[find]
                if (ends[find] + nums[i] < ends[find+1]) {
                    ends[find+1] = ends[find] + nums[i];
                }
            }
            maxLen = Math.max(maxLen, find + 1);
        }
        return maxLen;
    }

    /*
    * 给一堆信封每个信封长宽构成 [5,3],[2,1],[1,3],[2,2],[5,7],[1,1]
    * 354. 俄罗斯套娃信封问题
    * https://leetcode.cn/problems/russian-doll-envelopes/description/
    * */
    public int lengthOfLIS2_envelope(int[][] envelopes) {
        int max = 1;
        //排序:1、按信封宽 小->大排序 2、相同宽 则按 高 大->小
        //后面 将 高的数抽成一个 数组A
        //在数组A 找最长递增子序列
        return max;
    }

    public static void main(String[] args) {

    }
}
