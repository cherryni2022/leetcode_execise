package leetcode.array;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-16
 * https://leetcode.cn/problems/rotate-array/?envType=study-plan-v2&envId=top-100-liked
 * 189. 轮转数组
 */
public class rotate_189 {


    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        int count = gcd(k, n);
        for (int start = 0; start < count; ++start) {
            int current = start;
            int prev = nums[start];
            do {
                int next = (current + k) % n;
                int temp = nums[next];
                nums[next] = prev;
                prev = temp;
                current = next;
            } while (start != current);
        }
    }

    public int gcd(int x, int y) {
        return y > 0 ? gcd(y, x % y) : x;
    }

    //接近最好答案了, 循环交换, 但有些数据的交换是一个环,外循环不能简单地n次
    public void rotate3(int[] nums, int k) {
        int len = nums.length;
        //k次轮转,每len次就还原, 所以只用考虑k % len次
        int realK = k % len;
        //每个index 位置的数 轮转后的位置 (index + realK) % len
        // 从len-1的位置开始换
        int count = gcd(k, len);
        for (int start = 0; start < count; ++start) {
            int index = start;
            int last1 = nums[index];
            int last2 = 0;
            do {
                int nextIndex = (index + realK) % len;
                last2 = nums[nextIndex];
                nums[nextIndex] = last1;
                last1 = last2;
                index = nextIndex;
            } while (index != start);
        }

    }

    //空间复杂度O(n),时间复杂度O(n)
    public void rotate2(int[] nums, int k) {
        int len = nums.length;
        //k次轮转,每len次就还原, 所以只用考虑k % len次
        int realK = k % len;
        //每个index 位置的数 轮转后的位置 (index + realK) % len
        // 从len-1的位置开始换
        int[] arr = new int[len];
        for (int i = 0; i < len; i++) {
            arr[(i + realK)%len] = nums[i];
        }
        System.arraycopy(arr, 0, nums, 0, len);
    }




    //时间复杂度O(n*k) 一个case超时
    public void rotate1(int[] nums, int k) {
        int len = nums.length;
        //k次轮转,每len次就还原, 所以只用考虑k % len次
        int realK = k % len;
        //每个index 位置的数 轮转后的位置 (index + realK) % len
        for (int r = 1; r <= realK; r++) {
            int tmp = nums[len - 1];
            for (int i = len - 2; i >= 0; i--) {
                nums[i + 1] = nums[i];
            }
            nums[0] = tmp;
        }
    }

    public static void main(String[] args) {
//        int[] nums = {1,2,3,4,5,6,7};
        int[] nums = {-1,-100,3,99};
        int k = 2;
        rotate_189 test = new rotate_189();
        test.rotate(nums, k);
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + ",");
        }
        //System.out.println("ans:" + ans);
    }
}
