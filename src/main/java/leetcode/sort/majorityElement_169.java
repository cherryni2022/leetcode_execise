package leetcode.sort;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-02-26
 * https://leetcode.cn/problems/majority-element/?envType=study-plan-v2&envId=top-100-liked
 * 169. 多数元素
 * 思路1:基于hashMap 统计每个元素的次数
 * 思路2:如果将数组 nums 中的所有元素按照单调递增或单调递减的顺序排序，
 * 那么下标为 n/2 的元素（下标从 0 开始）一定是众数
 */
public class majorityElement_169 {
    public int majorityElement(int[] nums) {
        int n = nums.length;

        return 0;
    }

    public static void main(String[] args) {
        majorityElement_169 test = new majorityElement_169();
        int[] nums = {2,2,1,1,1,2,2};
        int ans = test.majorityElement(nums);
    }
}
