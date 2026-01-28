package leetcode.greedy;

import java.util.List;
import java.util.TreeSet;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-01-18
 * https://leetcode.cn/problems/smallest-range-covering-elements-from-k-lists/description/
 * 你有 k 个 非递减排列 的整数列表。找到一个 最小 区间，使得 k 个列表中的每个列表至少有一个数包含在其中。
 *
 * 我们定义如果 b-a < d-c 或者在 b-a == d-c 时 a < c，则区间 [a,b] 比 [c,d] 小。
 *
 *
 *
 * 示例 1：
 *
 * 输入：nums = [[4,10,15,24,26], [0,9,12,20], [5,18,22,30]]
 * 输出：[20,24]
 * 解释：
 * 列表 1：[4, 10, 15, 24, 26]，24 在区间 [20,24] 中。
 * 列表 2：[0, 9, 12, 20]，20 在区间 [20,24] 中。
 * 列表 3：[5, 18, 22, 30]，22 在区间 [20,24] 中。
 *
 * 示例 2：
 *
 * 输入：nums = [[1,2,3],[1,2,3],[1,2,3]]
 * 输出：[1,1]
 *
 * 思路: 利用有序表, 遍历每个列表的元素, 为了统计以每个数作为区间start的最短range范围
 * 同一时刻每个列表有一个元素在有序表中,封装node(value,listIdx,idx) -- 记录当前的range
 * 每次从有序表中 pop出最小的()
 */
public class SmallestRange_632 {
    class Obj {
        int value;
        int listIdx; //来自哪个list
        int currIdx; //来到当前list的index

        public Obj(int value, int listIdex, int currIdx) {
            this.value = value;
            this.listIdx = listIdex;
            this.currIdx = currIdx;
        }
    }

    public int[] smallestRange(List<List<Integer>> nums) {
        int[] ans = new int[2];
        TreeSet<Obj> set = new TreeSet<>((a,b) -> a.value != b.value ? a.value - b.value : a
                .listIdx - b.listIdx);
        for (int i = 0; i < nums.size(); i++) {
            set.add(new Obj(nums.get(i).get(0), i, 0));
        }

        int minRangeLen = Integer.MAX_VALUE;
        int rangeLeftV = 0;
        int rangeRightV = 0;
        Obj min, max;
        while (set.size() == nums.size()) {
            //获取最小值和最大值
            max = set.last();
            min = set.pollFirst();
            rangeLeftV = min.value;
            if (max.value - min.value < minRangeLen) {
                minRangeLen = max.value - min.value;
                rangeRightV = max.value;
                rangeLeftV = min.value;
            }
            //还没到当前list的结尾
            if (min.currIdx < nums.get(min.listIdx).size() - 1) {
                set.add(new Obj(nums.get(min.listIdx).get(min.currIdx+1), min.listIdx,
                        min.currIdx+1));
            }
        }

        return new int[] {rangeLeftV, rangeRightV};
    }
}
