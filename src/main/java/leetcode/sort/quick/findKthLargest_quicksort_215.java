package leetcode.sort.quick;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-17
 * https://leetcode.cn/problems/kth-largest-element-in-an-array/?envType=study-plan-v2&envId=top-100-liked
 * 215. 数组中的第K个最大元素
 */


public class findKthLargest_quicksort_215 {
    /*
     * 基于快速排序的选择
     * partition 完,判断q的位置是否为n-k
     * */
    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        int l = 0, r = n - 1;
        int q = 0;
        while (l <= r) {
            int x = nums[l + (int) Math.random()*(r - l + 1)];
            q = partition(nums, l ,r, x);
            if (q == n - k) break;
            if (q < n - k) {
                l = q + 1;
            } else {
                r = q - 1;
            }
        }

        return nums[n - k];
    }

    public int quickSelect(int[] nums, int l, int r, int k) {
        if (l == r) return nums[k];
        return l;
    }

    public void quickSort(int[] nums, int l, int r) {
        if (l >= r) return;
        int x = nums[l + (int) Math.random()*(r - l + 1)];
        int q = partition(nums, l ,r, x);
        quickSort(nums, l, q - 1);
        quickSort(nums, q + 1, r);
    }

    public int partition(int[] nums, int l, int r, int x) {
        int index = l;
        int xIdx = 0;
        int q = l;
        while (index <= r) {
            if (nums[index] <= x) {
                swap(nums, q, index);
                if (nums[q] == x) {
                    xIdx = q;
                }
                q++;
            }
            index++;
        }
        swap(nums, xIdx, q - 1);
        return q - 1;
    }

    public void swap(int[] nums, int x, int y) {
        int tmp = nums[x];
        nums[x] = nums[y];
        nums[y] = tmp;
    }

    public static void main(String[] args) {
        findKthLargest_quicksort_215 test = new findKthLargest_quicksort_215();

//        int[] nums = {3,2,3,1,2,4,5,5,6};
//        int ans = test.findKthLargest(nums, 4);

        int[] nums = {3,2,1,5,6,4};
        int ans = test.findKthLargest(nums, 2);
        System.out.println("ans:" + ans);
    }
}
