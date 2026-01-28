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
 */
public class dp_01knapsack {

    public static int MAXM = 101;

    public static int MAXT = 1001;

    public static int[] timeCost = new int[MAXM];

    public static int[] val = new int[MAXM];

    public static int[] dp = new int[MAXT];

    public static int n,t;


    public int compute3() {
        int[][] dp = new int[n+1][t+1];
        //i=0即什么物品都没有的情况dp[0][j]=0
        for (int i = 1; i <=n; i++) {
            for (int j = 0; j <=t; j++) {
                dp[i][j] = dp[i-1][j];
                if (j - timeCost[i] >=0) {
                    dp[i][j] = Math.max(dp[i-1][j - timeCost[i]] + val[i],
                            dp[i][j]);
                }
            }
        }
        return dp[n][t];
    }

    public int compute1() {
        int[][] dp1 = new int[n+1][t+1];
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <=t; j++) {
                //不要i号物品
                dp1[i][j] = dp1[i-1][j];
                if (j -timeCost[i]>=0) {
                    dp1[i][j] = Math.max(dp1[i-1][j],
                            dp1[i-1][j-timeCost[i]]+ val[i]);
                }
            }
        }
        return dp1[n][t];
    }

    public static int compute2() {
        int[] dp2 = new int[t+1];
        Arrays.fill(dp2, 0, t + 1, 0);
        for (int index = n; index >=1; index--) {
            for (int j = t; j >= timeCost[index]; j--) {
                //要index号物品与不要index号物品
                dp2[j] = Math.max(dp2[j-timeCost[index]]+ val[index], dp2[j]);
            }
        }
        return dp2[t];
    }

    public int recure_compute() {
        return recur_f(0, t);
    }

    public int recur_f(int index, int remainT) {
        if (index >= n) {
            return 0;
        }
        if (remainT < 0)
            return 0;

        //不要index
        int p = recur_f(index+1, remainT);
        //要index
        if (remainT >= timeCost[index]) {
            int p1 = recur_f(index+1, remainT-timeCost[index]) + val[index];
            p = Math.max(p, p1);
        }

        return p;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
        while (in.nextToken() != StreamTokenizer.TT_EOF) {
            t = (int)in.nval;
            in.nextToken();
            n = (int) in.nval;
            for (int i = 1; i <= n; i++) {
                in.nextToken();
                timeCost[i] = (int) in.nval;
                in.nextToken();
                val[i] = (int) in.nval;
            }
        }
        out.println(compute2());
        out.flush();
        out.close();
        br.close();
    }
}
