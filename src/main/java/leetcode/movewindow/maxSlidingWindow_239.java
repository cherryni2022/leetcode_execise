package leetcode.movewindow;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-01-05
 * https://leetcode.cn/problems/sliding-window-maximum/?envType=study-plan-v2&envId=top-100-liked
 * 239. 滑动窗口最大值
 * 给你一个整数数组 nums，有一个大小为 k 的滑动窗口从数组的最左侧移动到数组的最右侧。你只可以看到在滑动窗口内的 k 个数字。滑动窗口每次只向右移动一位。
 *
 * 返回 滑动窗口中的最大值
 *
 * 输入：nums = [1,3,-1,-3,5,3,6,7], k = 3
 * 输出：[3,3,5,5,6,7]
 * 解释：
 * 滑动窗口的位置                最大值
 * ---------------               -----
 * [1  3  -1] -3  5  3  6  7       3
 *  1 [3  -1  -3] 5  3  6  7       3
 *  1  3 [-1  -3  5] 3  6  7       5
 *  1  3  -1 [-3  5  3] 6  7       5
 *  1  3  -1  -3 [5  3  6] 7       6
 *  1  3  -1  -3  5 [3  6  7]      7
 *
 *  算法讲解054【必备】单调队列-上
 */
public class maxSlidingWindow_239 {
    //基于单调队列的思想
    //双端队列queue,维持了依次成为最大值的可能性
    //队列头部是窗口的最大值的下标,每次O(1)直接能拿到maxValue
    //r++ 窗口扩大时, 依次与queue的尾部比较, 如果nums[r] > last,依次弹出
    //原因在于 queue中 记录的窗口的下标 i, i < r && nums[i] < nums[r]
    //在窗口滑动过程中 r 肯定 比 i 后出窗口, 那么在窗口范围内, i永远不可能成为窗口的最大值
    //eg:nums[6,4,3,5,2,10,9,8,12]
    //index遍历nums的过程 ->
    // deque:[(0,6)] -> [(0,6),(1,4),(2,3)] ->
    //[(0,6),(3,5)] -> [(0,6),(3,5),(4,2)] -> [(5,10)] -> [(5,10),(6,9),(7,8)] -> [(8,12)]
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] winMax = new int[n - k + 1];
        int m = 0;
        int r = 0;
        int[] deque = new int[n];
        int qh = 0, qt = 0; //数组维护双端队列

        //先形成k-1的窗口 进deque的
        while (r < k-1) {
            while (qt > qh && nums[deque[qt-1]] < nums[r]) {
                qt--;
            }
            deque[qt++] = r;
            r++;
        }
        int winL = n - k + 1;
        //此时r = k-1 窗口为k
        while (m < winL && r < n) {
            //窗口扩大 nums[r]进来, 放入deque
            while (qt > qh && nums[deque[qt-1]] < nums[r]) {
                qt--;
            }
            deque[qt++] = r;
            //deque的头就是当前窗口的最大值
            winMax[m] = nums[deque[qh]];
            //考虑窗口的左侧右移,即从deque出去
            if (deque[qh] == m)
                qh++;
            m++;
            r++;
        }
        return winMax;
    }
}
