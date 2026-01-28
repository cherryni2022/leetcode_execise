package leetcode.sort.search;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-01
 * https://leetcode.cn/problems/find-peak-element/
 * 162. 寻找峰值
 * 峰值元素是指其值严格大于左右相邻值的元素
 * 分析: https://zhuanlan.zhihu.com/p/435533306
 */
public class findPeakElement_162 {

    public int findPeakElement(int[] nums) {

        int l = 0, r = nums.length - 1;

        while (l < r) {
            int mid = l + (r-l)/2;
            //在下降趋势中
            if (nums[mid] > nums[mid + 1]) {
                if (mid > 0 && nums[mid] > nums[mid-1]) {
                    return mid;
                }
                r = mid;
            } else {
                //在上升趋势中
                l = mid + 1;
            }
        }

        return l;
    }

    public static void main(String[] args) {

    }
}
