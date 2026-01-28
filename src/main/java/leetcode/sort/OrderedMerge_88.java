package leetcode.sort;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-19
 * https://leetcode.cn/problems/merge-sorted-array/?envType=study-plan-v2&envId=top-interview-150
 * 给你两个按 非递减顺序 排列的整数数组 nums1 和 nums2，另有两个整数 m 和 n ，分别表示 nums1 和 nums2 中的元素数目。
 *
 * 请你 合并 nums2 到 nums1 中，使合并后的数组同样按 非递减顺序 排列。
 *
 * 注意：最终，合并后数组不应由函数返回，而是存储在数组 nums1 中。为了应对这种情况，nums1 的初始长度为 m + n，其中前 m 个元素表示应合并的元素，后 n 个元素为 0 ，应忽略。nums2 的长度为 n
 */
public class OrderedMerge_88 {

    //思路一:利用一个额外的数组sorted[]接收有序数字,最终将结果回填nums1
    //时间复杂度o(m+n), 空间复杂度o(m+n)
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = 0;
        int p2 = 0;
        int[] sorted = new int[m+n];
        int curr;
        while (p1 < m || p2 < n) {
            if (p1 == m) {
                //nums1中数组已经遍历完,后面只需遍历nums2中的数
                curr = nums2[p2++];
            } else if (p2 == n) {
                //nums2中数组已经遍历完,后面只需遍历nums1中的数
                curr = nums1[p1++];
            } else if (nums1[p1] < nums2[p2]) {
                curr = nums1[p1++];
            } else {
                curr = nums2[p2++];
            }
            sorted[p1+p2-1] = curr;
        }
        for (int i = 0; i < m+n; i++) {
            nums1[i] = sorted[i];
        }
    }

    //思路二: 为了避免额外数组空间, nums1&nums2 从大到小遍历
    public void merge2(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m-1;
        int p2 = n-1;
        int tail = m + n -1;
        int curr;
        while (p1 >= 0 || p2 >=0) {
            if (p1 == -1) {
                curr = nums2[p2--];
            } else if (p2 == -1) {
                curr = nums1[p1--];
            } else if (nums1[p1] > nums2[p2]) {
                curr = nums1[p1--];
            } else {
                curr = nums2[p2--];
            }
            nums1[tail--] = curr;
        }
    }

}
