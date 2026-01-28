package leetcode.array;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-06-19
 * https://leetcode.cn/problems/gas-station/solutions/488357/jia-you-zhan-by-leetcode-solution/?envType=study-plan-v2&envId=top-interview-150
 *
 * 加油站
 * 在一条环路上有 n 个加油站，其中第 i 个加油站有汽油 gas[i] 升。
 *
 * 你有一辆油箱容量无限的的汽车，从第 i 个加油站开往第 i+1 个加油站需要消耗汽油 cost[i] 升。你从其中的一个加油站出发，开始时油箱为空。
 *
 * 给定两个整数数组 gas 和 cost ，如果你可以按顺序绕环路行驶一周，则返回出发时加油站的编号，否则返回 -1 。如果存在解，则 保证 它是 唯一 的。
 *
 * 思路一:
 * 从加油站 x出发，每经过一个加油站就加一次油（包括起始加油站）
 * 最后一个可以到达的加油站是 y（不妨设 x<y）
 * 能够得出结论：从 x,y 之间的任何一个加油站出发，都无法到达加油站y的下一个加油站
 * 代码思路:从0尝试看最远能到站点为m, 如果m<len-1, 则下一次尝试应该从m+1开始
 *
 * 一句话概括：如果x到达不了y+1，那么x-y之间的点也不可能到达y+1，
 * 因为中间任何一点的油都是拥有前面的余量的，所以下次遍历直接从y+1开始
 *
 */
public class canCompleteCircuit_150 {

    public int canCompleteCircuit(int[] gas, int[] cost) {
        int len = gas.length;
        int start = 0;
        while (start < gas.length) {
            int remain = 0;
            int i = 0;
            while (i < len) {
                int index = (start + i)%len;
                remain += gas[index] - cost[index];
                if (remain < 0) {
                    break;
                }
                i++;
            }
            if (i == len) {
                return start;
            } else {
                start += i + 1;
            }
        }
        return -1;
    }

}
