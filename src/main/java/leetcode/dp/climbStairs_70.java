package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-10
 * https://leetcode.cn/problems/climbing-stairs/?envType=study-plan-v2&envId=top-100-liked
 */
public class climbStairs_70 {

    public int climbStairs(int n) {

        return process2(n);
    }

    public int process2(int n) {
        if (n == 1) return 1;
        int before1 = 1;
        int before2 = 1;
        for (int i = 2; i <=n; i++) {
            int tmp = before1;
            before1 = before1 + before2;
            before2 = tmp;
        }
        return before1;
    }

    public int process(int n) {
        int[] ans = new int[n+1];
        //base case;
        ans[0] = 1;
        ans[1] = 1;
        for (int i = 2; i <=n; i++) {
            ans[i] = ans[i-1] + ans[i-2];
        }
        return ans[n];
    }

    //递归改备忘录
    public int recur_mem_process(int n, int[] mem) {
        if (n == 0 || n == 1) {
            return 1;
        }
        int ans = 0;
        if (mem[n-1] != -1) {
            ans += mem[n-1];
        } else {
            ans += recur_process(n - 1);
        }
        if (mem[n-2] != -1) {
            ans += mem[n-2];
        } else {
            ans += recur_process(n - 2);
        }
        mem[n] = ans;
        return ans;
    }

    public int recur_process(int n) {
        if (n == 0) {
            return 1;
        }
        int ans = 0;
        if (n == 1) {
            ans = recur_process(0);
        } else {
            ans = recur_process(n - 1) + recur_process(n - 2);
        }
        return ans;
    }

    public static void main(String[] args) {
        climbStairs_70 test = new climbStairs_70();
        int ans = test.climbStairs(3);
        System.out.println("ans:" + ans);
    }
}
