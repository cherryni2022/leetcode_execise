package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-24
 * 测试链接 : https://www.luogu.com.cn/problem/P1064
 * 测试链接 : https://www.nowcoder.com/practice/f9c6f980eeec43ef85be20755ddbeaf4
 */
// 有依赖的背包(模版)
// 物品分为两大类：主件和附件
// 主件的购买没有限制，钱够就可以；附件的购买有限制，该附件所归属的主件先购买，才能购买这个附件
// 例如，若想买打印机或扫描仪这样的附件，必须先购买电脑这个主件
// 以下是一些主件及其附件的展示：
// 电脑：打印机，扫描仪 | 书柜：图书 | 书桌：台灯，文具 | 工作椅：无附件
// 每个主件最多有2个附件，并且附件不会再有附件，主件购买后，怎么去选择归属附件完全随意，钱够就可以
// 所有的物品编号都在1~m之间，每个物品有三个信息：价格v、重要度p、归属q
// 价格就是花费，价格 * 重要度 就是收益，归属就是该商品是依附于哪个编号的主件
// 比如一件商品信息为[300,2,6]，花费300，收益600，该商品是6号主件商品的附件
// 再比如一件商品信息[100,4,0]，花费100，收益400，该商品自身是主件(q==0)
// 给定m件商品的信息，给定总钱数n，返回在不违反购买规则的情况下最大的收益
// 测试链接 : https://www.luogu.com.cn/problem/P1064
// 测试链接 : https://www.nowcoder.com/practice/f9c6f980eeec43ef85be20755ddbeaf4
// 请同学们务必参考如下代码中关于输入、输出的处理
// 这是输入输出处理效率很高的写法
// 提交以下的所有代码，并把主类名改成"Main"，可以直接通过

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class dp01_DependentKnapsack {

    public static int MAXN = 33001;

    public static int MAXM = 61;

    //每种商品的 花销和价值
    public static int[] costs = new int[MAXM];

    public static int[] weight = new int[MAXM];

    public static boolean[] king = new boolean[MAXM];
    //记录有哪些主件, host[i] 记录的主件编号
    public static int[] host = new int[MAXM];

    //主件->附件
    public static int[][] follows = new int[MAXM][2];

    //统计主件有多少附件 fans[i] >0 表示i是主件
    public static int[] fans = new int[MAXM];

    public static int totalMoney, n, main;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
        while (in.nextToken() != StreamTokenizer.TT_EOF) {
            totalMoney = (int)in.nval;
            in.nextToken();
            n = (int)in.nval;
            int cost, val, q;
            for (int i = 1; i <= n; i++) {
                fans[i] = 0;
            }
            for (int i = 1; i <=n; i++) {
                in.nextToken(); cost = (int) in.nval;
                in.nextToken(); val = (int) in.nval;
                in.nextToken(); q = (int) in.nval;
                costs[i] = cost;
                weight[i] = val;
                king[i] = (q == 0);
                if (q == 0) host[main++] = i;
                if (q != 0) {
                    follows[q][fans[q]++] = i;
                }
            }
            out.println(compute());
        }
        out.flush();
        out.close();
        br.close();
    }

    public static int compute() {
        //dp[i][j] 选前i种商品,花费不超过j 的 最大满意度
        int[][] dp = new int[main + 1][totalMoney + 1];
        //初始化dp[0][j] = 0 满意度为0
        for (int i = 1; i <= main; i++) {
            int mainIndex = host[i-1];
            for (int j = 0; j <= totalMoney; j++) {
                //可能性1 : 不考虑当前主商品,不选第i个主件
                dp[i][j] = dp[i-1][j];
                //可能性2 : 考虑当前主商品，只要主,选第i个主件 不选附件
                if (j - costs[mainIndex] >= 0) {
                    dp[i][j] = Math.max(dp[i][j],dp[i-1][j - costs[mainIndex]]
                            + weight[mainIndex]);

                }
                int fan1Index = fans[i] >= 1 ? follows[i][0] : -1;
                int fan2Index = fans[i] >= 2 ? follows[i][1] : -1;

                // 选-附件1
                if (fan1Index != -1 && j - costs[mainIndex] - costs[fan1Index] >=0) {
                    // 可能性3 : 主 + 附1
                    dp[i][j] = Math.max(dp[i][j],
                            dp[i-1][j - costs[mainIndex] - costs[fan1Index]]
                                    + weight[mainIndex] +
                                    weight[fan1Index]);
                }
                // 选/不选-附件2
                if (fan2Index != -1 && j - costs[mainIndex] - costs[fan2Index] >= 0) {
                    // 可能性4 : 主 + 附2
                    dp[i][j] = Math.max(dp[i][j],
                            dp[i-1][j - costs[mainIndex] - costs[fan2Index]] +
                            weight[mainIndex] +
                            weight[fan2Index]);
                }
                if (fan1Index != -1 && fan2Index != -1 &&
                        j - costs[mainIndex] - costs[fan1Index] - costs[fan2Index] >= 0) {
                    // 可能性5 : 主 + 附1 + 附2
                    dp[i][j] = Math.max(dp[i][j],
                            dp[i-1][j - costs[mainIndex] - costs[fan1Index] - costs[fan2Index]] +
                                    weight[mainIndex] +
                                    weight[fan1Index] +
                                    weight[fan2Index]);
                }
            }
        }
        return dp[main][totalMoney];
    }
}
