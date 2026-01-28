package leetcode.company;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-27
 * 来自神策
 * 一个数组 arr 代表股票n天的价格
 * 指标X:任意两天的股价之和 - 此两天的间隔
 * 比如第三天 price=10
 * 第9天 price = 30
 * X = 10 + 30 - (9-3) = 24
 * 返回arr中最大的X
 */
public class maxXFromStock {

    //对于任意两index i,j i < j
    // X = arr[i] + arr[j] - (j-i)
    //   = arr[i] + i + arr[j] - j
    // 那么遍历数组到任意j的位置，计算arr[j] - j, 想要X 尽量大
    // 就是要找j之前所有i arr[i]+i 最大，这正是可以在遍历过程中维护更新的preBest
    public int maxX(int[] arr) {
        if (arr == null || arr.length <2)
            return -1;
        int preBest = arr[0];
        int bestAns = 0;
        for (int i = 1; i < arr.length; i++) {
            bestAns = Math.max(bestAns, preBest + arr[i] - i);
            preBest = Math.max(preBest, arr[i] + i);
        }
        return bestAns;
    }
}
