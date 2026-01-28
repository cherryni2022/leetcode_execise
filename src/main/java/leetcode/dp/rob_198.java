package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-10
 * https://leetcode.cn/problems/house-robber/?envType=study-plan-v2&envId=top-100-liked
 * 输入：[1,2,3,1]
 * 输出：4
 * 解释：偷窃 1 号房屋 (金额 = 1) ，然后偷窃 3 号房屋 (金额 = 3)。
 *      偷窃到的最高金额 = 1 + 3 = 4
 *
 * 相邻的数不能同时选
 */
public class rob_198 {

    /*
    *
    *
    * */
    public int rob(int[] nums) {
        int len = nums.length;
        if (len == 1) return nums[0];
        /*int[] mem = new int[len];
        for (int i = 0; i < len; i++)
            mem[i] = -1;
        mem[0] = nums[0];
        mem[1] = Math.max(nums[0], nums[1]);*/
        int before2 = nums[0];
        int before1 = Math.max(nums[0], nums[1]);
        for (int i = 2; i < len; i++) {
            int tmp = before1;
            before1 = Math.max(before1, before2 + nums[i]);
            before2 = tmp;
            //mem[i] = Math.max(mem[i-1], mem[i-2] + nums[i]);
        }
        //recur_mem_process(nums, len - 1, mem);
        //return mem[len-1];
        return before1;
    }

    public int recur_mem_process(int[] nums, int index, int[] mem) {
        if (index == 0) {
            return mem[0];
        }
        if (index == 1) {
            return mem[1];
        }
        int p1 = 0;
        if (mem[index - 1] != -1) {
            p1 = mem[index - 1];
            System.out.println("index:" + index + ", p1 from mem:" + p1);
        } else {
            p1 = recur_process(nums, index - 1);
            System.out.println("index:" + index + ", p1 from recur:" + p1);
        }
        int p2 = 0;
        if (mem[index - 2] != -1) {
            p2 = mem[index - 2] + nums[index];
            System.out.println("index:" + index + ", p2 from mem:" + p2);
        } else {
            p2 = recur_process(nums, index - 2) + nums[index];
            System.out.println("index:" + index + ", p2 from recur:" + p2);
        }
        mem[index] = Math.max(p1, p2);
        System.out.println();
        return mem[index];
    }

    public int recur_process(int[] nums, int index) {
        if (index == 0) {
            return nums[0];
        }
        if (index == 1) {
            return Math.max(nums[0], nums[1]);
        }
        int p1 = recur_process(nums, index - 1);
        int p2 = recur_process(nums, index - 2) + nums[index];
        return Math.max(p1, p2);
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,1};
        rob_198  test = new rob_198();
        int ans = test.rob(nums);
        System.out.println("ans:" + ans);
    }

}
