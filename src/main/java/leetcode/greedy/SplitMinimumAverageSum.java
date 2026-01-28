package leetcode.greedy;

import leetcode.sort.Heap.MaxHeap;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-01-18
 * // 平均值最小累加和
 * // 给定一个数组arr，长度为n
 * // 再给定一个数字k，表示一定要将arr划分成k个集合
 * // 每个数字只能进一个集合
 * // 返回每个集合的平均值都累加起来的最小值
 * // 平均值向下取整
 * // 1 <= n <= 10^5
 * // 0 <= arr[i] <= 10^5
 * // 1 <= k <= n
 * // 来自真实大厂笔试，没有在线测试，对数器验证
 *
 * 贪心: 让最小的k-1个数 自成一个集合
 * 所有其他数成一个集合
 */
public class SplitMinimumAverageSum {
    // 暴力方法
    // 为了验证
    // 每个数字做出所有可能的选择
    // 时间复杂度O(k的n次方)
    public static int minAverageSum1(int[] arr, int k) {
        //每个集合的sum
        int[] sum = new int[k];
        //每个集合放了几个数
        int[] cnt = new int[k];
        return recur(arr, 0, sum, cnt);
    }

    //对每个数 每个集合都试一遍
    public static int recur(int[] arr, int index, int[] sum, int[] cnt) {
        //每个数都放完了- 一种策略
        if (index == arr.length) {
            int ans = 0;
            for (int i = 0; i < cnt.length; i++) {
                if (cnt[i] == 0) {
                    //不合法 -- 该集合没放任何数
                    return Integer.MAX_VALUE;
                }
                ans += sum[i]/cnt[i];
            }
            return ans;
        } else {
            int ans = Integer.MAX_VALUE;
            //每个集合试一遍,返回最小的ans
            for (int i = 0; i < sum.length; i++) {
                sum[i] += arr[index];
                cnt[i]++;
                ans = Math.min(recur(arr, index+1, sum, cnt), ans);
                sum[i] -= arr[index];
                cnt[i]--;
            }

            return ans;
        }
    }

    //贪心算法
    public static int minAverageSum(int[] arr, int k) {
        return 0;
    }
}
