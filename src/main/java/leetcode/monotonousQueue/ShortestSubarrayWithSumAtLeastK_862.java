package leetcode.monotonousQueue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-01-18
 * https://leetcode.cn/problems/shortest-subarray-with-sum-at-least-k/description/
 * 862. 和至少为 K 的最短子数组
 *
 * 给你一个整数数组 nums 和一个整数 k ，找出 nums 中和至少为 k 的 最短非空子数组 ，并返回该子数组的长度。如果不存在这样的 子数组 ，返回 -1 。
 *
 * 子数组 是数组中 连续 的一部分。
 *
 *
 *
 * 示例 1：
 *
 * 输入：nums = [1], k = 1
 * 输出：1
 * 示例 2：
 *
 * 输入：nums = [1,2], k = 4
 * 输出：-1
 * 左程云 class055
 * 利用单调队列思想
 * 1、计算数组的前缀和
 * 2、维持一个队列: 头->尾 从小到大
 * 3、前缀和从尾部进队列 如果比当前last大直接进, 否则queue从尾部弹出数直到
 * queue的last比 当前数小
 * 4、每个数: 以nums[i] 结尾的前缀和sum_i >=k, 要找中间一段sum(j,i)>=k,
 * 就是要 看前面哪个sum_j<= sum_i-k 且j越大越好
 * 从queue的头部开始查看
 */
public class ShortestSubarrayWithSumAtLeastK_862 {

    public int shortestSubarray(int[] nums, int k) {
        //代表前k个数的前缀和
        int[] prefixSum = new int[nums.length + 1];
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            prefixSum[i+1] = sum;
        }

        int[] queue = new int[nums.length];
        int ans = Integer.MAX_VALUE;
        int head = 0;
        int tail = 0;
        for (int i = 0; i < nums.length; i++) {
            //从queue头部开始看 记录的index 是否达标,达标就往后继续看
            while (head != tail && prefixSum[i] - prefixSum[queue[head]] >=k) {
                ans = Math.min(ans, i - queue[head]);
                head++;
            }
            //从尾部加入当前i的前缀和 维持小->大
            while (head != tail && prefixSum[i] <= queue[tail-1]) {
                tail--;
            }
            queue[tail++] = prefixSum[i];
        }

        return ans != Integer.MAX_VALUE ? ans : -1;
    }

}
