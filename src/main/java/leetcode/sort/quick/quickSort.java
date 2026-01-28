package leetcode.sort.quick;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-25
 */
public class quickSort {


    //记录每次partition2 =x的区间
    int first;
    int last;

    //荷兰国旗问题, 优化的快排, 每次划分 <x, =x, >x, =x的可能有多个数都排除掉
    public void quick2(int[] nums, int l, int r) {
        if (l >=r)
            return;
        int rand = (int)(Math.random()* (r-l+1));
        int x = nums[l + rand];
        partition2(nums, l, r, x);
        int left = first;
        int right = last;
        quick2(nums, l, left-1);
        quick2(nums, right+1, r);
    }

    /*
     * 思路：划分三个区域
     * 1、<a 的位置是 <x的区域
     * 2、a~b 是 预留=x的区域
     * 3、>b 的是都是 >x的区域
     * */
    public void partition2(int[] nums, int l, int r, int x) {
        // l < r
        first = l;
        last = r;
        int i = l;
        while (i <= last) {
            if (nums[i] == x) {
                i++;
            } else if (nums[i] < x) {
                swap(nums, first, i);
                first++;
                i++;
            } else {
                swap(nums, i, last);
                last--;
            }
        }
    }

    public void quick(int[] nums, int l, int r) {
        if (l >= r) {
            return;
        }
        int x = nums[l + (int)(Math.random()*(r - l + 1))];
        int mid = partition(nums, l, r, x);
        quick(nums, l, mid - 1);
        quick(nums, mid + 1, r);
    }

    /*
    * 思路：划分两个区域
    * 1、<q 的位置是 <=x的区域
    * 2、>=q 的是都是 >x的区域
    * */
    public int partition(int[] nums, int l, int r, int x) {
        // <q 的位置是 <=x的数
        int q = l;
        int xi = 0;
        //遍历l~r的过程中 l~q-1 是<=x的数
        //q ~ i-1 是>x的数
        // 1、nums[i]<=x时, swap(nums[a],nums[i]), a++, i++, 此时<=x的区间扩大
        // 2、nums[i]>x: i++
        for (int i = l; i <=r; i++) {
            if (nums[i] <= x) {
                swap(nums, q, i);
                if (nums[q] == x) {
                    xi = q;
                }
                q++;
            }
        }
        swap(nums, xi, q-1);
        return q-1;
    }

    //与partition一样
    public int partition1(int[] nums, int l, int r, int x) {
        int q = l;
        int xIdx = l;
        //遍历 l~r
        int index = l;
        while (index <= r) {
            if (nums[index] <= x) {
                swap(nums, q, index);
                if (nums[index] == x) {
                    //记录下x的位置,最后需要将x放到<x 和 >x 两段的中间,交换到q-1
                    //x 可能出现不止一次,无所谓只需要找到一个放中间就行
                    xIdx = q;
                }
                q++;
                index++;
            } else {
                index++;
            }
        }
        swap(nums, xIdx, q-1);
        return q-1;
    }

    public void swap(int[] nums, int x, int y) {
        int tmp = nums[x];
        nums[x] = nums[y];
        nums[y] = tmp;
    }


    public static void main(String[] args) {

    }
}
