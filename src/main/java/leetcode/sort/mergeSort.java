package leetcode.sort;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-12-19
 */
public class mergeSort {

    public void sort(int[] nums) {
        int n = nums.length;
        int[] help = new int[n];

    }

    public void mergeSort(int[] nums, int[] help, int l, int r) {
        if (l == r)
            return;
        int mid = l + (r-l)/2;
        mergeSort(nums, help, l, mid);
        mergeSort(nums, help,mid+1, r);
        merge(nums, help,l, mid, r);
    }

    public void merge(int[] nums, int[] help, int l, int m, int r) {
        //l ~ m 有序, m+1 ~r 有序
        int a = l;
        int b = m+1;
        int i = l;
        while (a <= m && b <= r) {
            help[i++] = (nums[a] <= nums[b]) ? nums[a++] : nums[b++];
        }
        while (a <= m) {
            help[i++] = nums[a++];
        }
        while (b <= r) {
            help[i++] = nums[b++];
        }
        for (int k = l; k <= r; k++) {
            nums[l] = help[k];
        }
    }

    //非递归版本
    //取不断取 步长1,2,4...n, 每次翻倍
    public void mergeSort2(int[] nums) {
        int n = nums.length;
        int[] help = new int[n];
        int step = 1;
        while (step < n) {
            //左部分 0~ step-1 (<r)
            //右部分 step~ 2*step-1(<r)
            int l = 0;
            while (l < n) {
                int mid = Math.min(l + step - 1, n-1);
                if (mid + 1 >=n) {
                    //没有右部分了
                    break;
                }
                int r = Math.min(l + 2*step-1, n-1);
                merge(nums, help, l, mid, r);
                l = r + 1;
            }

            step *= 2;
        }
    }
}
