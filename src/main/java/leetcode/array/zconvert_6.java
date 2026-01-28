package leetcode.array;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-25
 * https://leetcode.cn/problems/zigzag-conversion/?envType=study-plan-v2&envId=top-interview-150
 * 6. Z 字形变换
 * 将一个给定字符串s根据给定的行数 numRows,以从上往下、从左到右进行 Z 字形排列。
 *
 * 比如输入字符串为 "PAYPALISHIRING" 行数为 3 时，排列如下：
 *
 * P   A   H   N
 * A P L S I I G
 * Y   I   R
 * 之后，你的输出需要从左往右逐行读取，产生出一个新的字符串，比如："PAHNAPLSIIGYIR"。
 *
 * 请你实现这个将字符串进行指定行数变换的函数：
 * 分析: 每个周期
 * 会向下填写 r 个字符,然后向右上继续填写r−2 个字符,最后回到第一行,
 * 因此 Z 字形变换的周期 t=r+r−2=2r−2，
 * 每个周期会占用矩阵上的 1+r−2=r−1 列
 *
 * 如果用矩阵模拟: 「n/t」个周期, 每个周期 r-1 列, 矩阵的总列数 (n/t) * (r-1)
 *
 * 若当前字符下标i满足 i mod t<r−1, 则向下移动，否则向右上移动
 */
public class zconvert_6 {
    public String convert(String s, int numRows) {
        int n = s.length(), r = numRows;
        if (r == 1 || r >= n) {
            return s;
        }


        int t = r * 2 - 2;
        int c = (n + t - 1) / t * (r - 1);
        char[][] mat = new char[r][c];

        //矩阵坐标
        int x = 0, y = 0;
        for (int i = 0; i < n; i++) {
            mat[x][y] = s.charAt(i);

            //每个周期的哪个位置
            if ( i % t < (r-1)) {
                x++; //向下移动
            } else {
                //向右移动
                x--;
                y++;
            }
        }

        StringBuffer ans = new StringBuffer();
        for (char[] row : mat) {
            for (char ch : row) {
                if (ch != 0) {
                    ans.append(ch);
                }
            }
        }

        return ans.toString();
    }

    public static void main(String[] args) {
        zconvert_6 test = new zconvert_6();
        String s = "";
        int numRows = 3;
        test.convert(s, numRows);
    }
}
