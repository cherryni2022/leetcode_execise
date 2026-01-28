package leetcode.interval;

import java.util.PriorityQueue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-14
 */
/*
* 找到能覆盖 最多个interval 的最小重叠区域
* 对应的leetcode是哪题?
* */
public class maxOverlapInterval {
    public void maxOverlap(int[][] intervals) {
        //1、按区间 start 从小到大排序 sortedInterval

        //2、分析:重叠区域肯定是某个interval的start为 rstart, 以某个interval的end 为 rend
        // 遍历sortedInterval 实际是看以每个interval.start 为起点能找到最多多少个相交的区间,
        // 然后求所有这些 overlap的最大值
        // 基于已按start 排序的interval, intervalA, intervalB 所谓overlap即
        // intervalA.start <= intervalB.start < intervalA.end
        //考虑currInterval, 其实就是要看目前有多少个之前interval 的end > curr.start
        // 避免每次还要从头遍历看之前的interval.end 是否比currInterval.start 大
        // 所以维护一个已经遍历过的interval.end 的排序容器比如最小堆heap 是可以的
        // 算法的时间复杂度是 O(n*logn)
        //minHeap 中记录所有interval end的排序
        PriorityQueue minHeap = new PriorityQueue();
        // currInterval 每次从minHeap中 pop出所有 <= currInterval.start的 end,
        // 且currInterval.end 入heap
        // 还有其他什么方法？


    }
}
