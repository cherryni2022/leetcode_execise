package leetcode.dp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-22
 * bytedance-006. 夏季特惠
 * https://leetcode.cn/problems/tJau2o/description/
 * 只要满足获得的总优惠金额不低于超过预算的总金额
 */
public class dp01_BuyGoodsHaveDiscount {

    public static int MAXN = 501;

    public static int MAXX = 100001;

    public static int[] cost = new int[MAXN];
    public static long[] val = new long[MAXN];

    public static long[] dp = new long[MAXX];
    public static int n, m, x;

    public static long compute1() {
        long[][] dp1 = new long[m][x+1];

        for (int i = 1; i <= m; i++) {
            for (int j = cost[i]; j <= x; j++) {
                dp1[i][j] = Math.max(dp1[i-1][j], dp1[i-1][j-cost[i]]+val[i]);
            }
        }
        return dp1[m][x];
    }

    public static long compute2() {
        //cost,val 中 1~m-1 的值有效
        Arrays.fill(dp, 0, x + 1, 0);
        for (int i = 1; i <= m-1; i++) {
            for (int j = x; j >= cost[i]; j--) {
                dp[j] = Math.max(dp[j], dp[j - cost[i]] + val[i]);
            }
        }
        return dp[x];
    }


    public static void main1(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
        while (in.nextToken() != StreamTokenizer.TT_EOF) {
            n = (int) in.nval;
            m = 1;
            in.nextToken();
            x = (int) in.nval;
            long ans = 0;
            long happy = 0;
            for (int i = 1, pre, cur, well; i <= n; i++) {
                // 原价
                in.nextToken(); pre = (int) in.nval;
                // 现价
                in.nextToken(); cur = (int) in.nval;
                // 快乐值
                in.nextToken(); happy = (long) in.nval;
                well = pre - cur - cur;
                // 如下是一件"一定要买的商品"
                // 预算 = 100，商品原价 = 10，打折后 = 3
                // 那么好处(well) = (10 - 3) - 3 = 4
                // 所以，可以认为这件商品把预算增加到了104！一定要买！
                // 如下是一件"需要考虑的商品"
                // 预算 = 104，商品原价 = 10，打折后 = 8
                // 那么好处(well) = (10 - 8) - 8 = -6
                // 所以，可以认为这件商品就花掉6元！
                // 也就是说以后花的不是打折后的值，是"坏处"
                if (well >= 0) {
                    x += well;
                    ans += happy;
                } else {
                    cost[m] = -well;
                    val[m++] = happy;
                }
            }
            ans += compute2();
            out.println(ans);
        }
        out.flush();
        out.close();
        br.close();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
        while (in.nextToken() != StreamTokenizer.TT_EOF) {
            n = (int)in.nval;
            //真正需要选的游戏
            m = 1;
            in.nextToken();
            x = (int) in.nval;
            long happy = 0;
            long ans = 0;
            //只要满足获得的总优惠金额不低于超过预算的总金额
            //pre_总 - curr_总 >= curr_总 - X_预算
            //pre_总 - curr_总 - curr_总 >= - X_预算
            // -(pre_总 - curr_总 - curr_总) <= X_预算
            // 也就是对1~n 个游戏 每个 -(pre-2*curr) 总和小于X_预算
            //背包问题处理的每个值应该是非负(更方便处理),所以 如果 -(pre-2*curr)<0即
            //pre-2*curr >0 时 移到等式右边，即加到X_预算
            for (int i = 1, pre, curr, well; i <= n; i++) {
                in.nextToken();
                pre = (int) in.nval;
                in.nextToken();
                curr = (int) in.nval;
                in.nextToken();
                happy = (long) in.nval;
                well = pre - curr - curr;
                if (well >= 0) {
                    x += well;
                    ans += happy;
                } else {
                    cost[m] = -well;
                    val[m++] = happy;
                }
            }
            ans += compute2();
            out.println(ans);

        }
        out.flush();
        out.close();
        br.close();
    }
}
