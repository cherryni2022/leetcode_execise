package leetcode.sort.search;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-02-28
 * https://leetcode.cn/problems/median-of-two-sorted-arrays/?envType=study-plan-v2&envId=top-100-liked
 * 4. 寻找两个正序数组的中位数
 * 给定两个大小分别为 m 和 n 的正序（从小到大）数组 nums1 和 nums2。请你找出并返回这两个正序数组的 中位数 。
 *
 * 算法的时间复杂度应该为 O(log (m+n))
 * 思路一:将两个数组mergeSort 找中位数 - 时间复杂度O(m+n),空间复杂度O(m+n)
 * 思路二:还是merge排序的思路,但分别用两指针index 遍历nums1,nums2 直到中位数的位置
 *      --- 时间复杂度O(m+n),空间复杂度O(1)
 * 思路三: 二分查找,找两有序数据第k小的数, 其中k = (m+n)/2 或 k = (m+n)/2 + 1
 */
public class findMedianSortedArrays_4 {
    /**/
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int m = nums1.length;
        int n = nums2.length;
        boolean singleMid = ((m+n)%2==1);
        int median = (m+n)/2;
        int p = 0;
        int q = 0;
        int medCnt = 0;
        int curr = -1;
        int last = curr;
        while (p < m && q < n && medCnt < median + 1) {
            if (nums1[p] < nums2[q]) {
                last = curr;
                curr = nums1[p];
                p++;
            } else if (nums1[p] > nums2[q]) {
                last = curr;
                curr = nums2[q];
                q++;
            }
            medCnt++;
        }
        System.out.println("curr:" + curr + ",last:" + last);
        System.out.println("p:" + p + ",q:" + q + ",medCnt:" + medCnt + ",median:" + median);
        if (p >= m) {
            while (q < n && medCnt < median + 1) {
                last = curr;
                curr = nums2[q];
                q++;
            }
        } else {
            while (p < m && medCnt < median + 1) {
                last = curr;
                curr = nums1[p];
                p++;
            }
        }
        System.out.println("p:" + p + ",q:" + q + ",medCnt:" + medCnt + ",median:" + median);
        if(singleMid){
            return curr;
        } else{
            return (curr+last)/2.0;
        }
    }

    public static void main(String[] args) {
        findMedianSortedArrays_4 test = new findMedianSortedArrays_4();
        int[] nums1 = {1};
        int[] nums2 = {2,3};
        double ans = test.findMedianSortedArrays(nums1, nums2);
        System.out.println("ans:" + ans);
    }
}
