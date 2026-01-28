package leetcode.movewindow;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-15
 * https://www.bilibili.com/video/BV1sG4y1m7W9?p=94&vd_source=e025868df21a8cbae39961bfb3268718
 * 视频P94
 *
 * 683. K 个关闭的灯泡(leecode plus)
 * 有n个灯泡, 一个数组A是每个小时点亮的灯 {6,1,8,3,2,7,4,9,5}
 * 第1小时 6号灯点亮, 2小时 1号灯亮 ...
 * 给定数字k --- 计算哪个时刻存在灯 i和j 中间有k个灯没亮
 * -- 即这k个灯亮的时刻都大于i,j的点亮时刻 min(k个灯) > max(i,j的点亮时刻)
 * 思路:
 * 1、通过数组A 加工出数组B: 每个灯点亮的时刻
 * 2、遍历B的过程中维护滑动窗口k大小:
 */
public class kslots {
    public void kEmptySlots(int[] bulbs, int k) {

    }

    public static int kEmptySlots2(int[] bulbs, int k) {
        int n = bulbs.length;
        int[] days = new int[n];
        for (int i = 0; i < n; i++) {
            days[bulbs[i]-1] = i + 1;
        }
        int ans = Integer.MAX_VALUE;
        for (int left = 0, mid = 1, right = k + 1; right < n; mid++) {// 验证指针mid
            //其实是两种情况,left和right窗口k中间的灯:
            //1、mid 还未考察完k窗口
            //2、mid已经来到right,k窗口已经考察完满足要求
            if (days[mid] <= Math.max(days[left], days[right])) {
                if (mid == right) {
                    ans = Math.min(ans, Math.max(days[left], days[right]));
                    left = mid;
                    right = mid + k + 1;
                }
            }
        }
        return (ans == Integer.MAX_VALUE) ? -1 : ans;
    }
}
