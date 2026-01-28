package leetcode.movewindow;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-01-06
 *
 * https://www.luogu.com.cn/problem/P2698
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class FallingWaterSmallestFlowerPot_luogu {

    public static int MAXN = 100005;

    public static int[][] arr = new int[MAXN][2];

    //n 行数据点, d 是限制条件
    public static int n, d;

    public static int[] maxDeque = new int[MAXN];

    public static int[] minDeque = new int[MAXN];

    public static int maxh, maxt, minh, mint;


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
        while (in.nextToken() != StreamTokenizer.TT_EOF) {
            n = (int) in.nval;
            in.nextToken();
            d = (int) in.nval;
            for (int i = 0; i < n; i++) {
                in.nextToken();
                arr[i][0] = (int) in.nval;
                in.nextToken();
                arr[i][1] = (int) in.nval;
            }
            int ans = compute();
            out.println(ans == Integer.MAX_VALUE ? -1 : ans);
        }
        out.flush();
        out.close();
        br.close();
    }

    public static int compute() {
        int ans = Integer.MAX_VALUE;
        //先按arr[0]排序,即按数据点的x 排序
        Arrays.sort(arr, 0, n, (a,b) -> a[0] - b[0]);
        //窗口+单调队列的思想
        int l = 0, r = 0;
        while (l < n) {
            //check 每个左端l 对应的r能扩的满足条件d的窗口
            while (r < n && !isOK()) {
                push(r);
                r++;
            }
            if (isOK()) {
                ans = Math.min(ans, arr[r - 1][0] - arr[l][0]);
            }
            pop(l);
            l++;
        }

        return ans;
    }

    public static boolean isOK() {
        int maxV = maxh < maxt ? arr[maxDeque[maxh]][1] : 0;
        int minV = minh < mint ? arr[minDeque[minh]][1] : 0;
        return maxV - minV >= d;
    }

    public static void push(int r) {
        while (maxh < maxt && arr[maxDeque[maxt-1]][1] <= arr[r][1]) {
            maxt--;
        }
        maxDeque[maxt++] = r;

        while (minh < mint && arr[minDeque[mint-1]][1] >= arr[r][1]) {
            mint--;
        }
        minDeque[mint++] = r;
    }

    public static void pop(int l) {
        if (maxh < maxt && maxDeque[maxh] == l) {
            maxh++;
        }

        if (minh < mint && minDeque[minh] == l) {
            minh++;
        }
    }

}
