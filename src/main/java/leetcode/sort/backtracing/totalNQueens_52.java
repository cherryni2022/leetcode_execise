package leetcode.sort.backtracing;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-07-04
 *
 * https://leetcode.cn/problems/n-queens-ii/?envType=study-plan-v2&envId=top-interview-150
 *
 * n 皇后问题 研究的是如何将 n 个皇后放置在 n × n 的棋盘上，并且使皇后彼此之间不能相互攻击。
 *
 * 给你一个整数 n ，返回 n 皇后问题 不同的解决方案的数量。
 */
public class totalNQueens_52 {

    public int totalNQueens(int n) {
        int ans = 0;
        //即n=8个皇后 有效位是 00000000 11111111
        int bitLimit = (1 << n) - 1;
        ans = recurNQueens(n, bitLimit,0, 0, 0, 0);
        return ans;
    }

    //基于位图优化
    //col 1的位表示已被占col列冲突
    //leftDiagonals 1的位表示左对角的位置已被占不可用冲突
    //rightDiagonals 1的位表示右对角的位置已被占不可用冲突
    public int recurNQueens(int n, int bitLimit,
            int rowIndex, int colBit, int leftBit, int
            rightBit) {
        int ans = 0;
        //一个有效的方案
        if (rowIndex == n && ((colBit & bitLimit) == bitLimit)) {
            return 1;
        }

        //所有1的代表可用的位置
        int validPos = bitLimit & (~(colBit | leftBit | rightBit));

        //依次取 最右边的1位置 x & (~x + 1)
        //eg: 0011 1010 => 0000 0010
        //不过现在必须每次获取col的位置填到path中
        int colPos = 0;
        while (validPos > 0) {
            int newCol = validPos & (~validPos + 1);


            //int newCol = 1 << colPos;
            int nextCol = (colBit | newCol) & bitLimit;
            int nextLeft = ((leftBit | newCol) << 1) & bitLimit;
            int nextRight = ((rightBit | newCol) >> 1) & bitLimit;

            ans += recurNQueens(n, bitLimit, rowIndex+1,
                    nextCol, nextLeft, nextRight);

            validPos = validPos ^ newCol;
        }

        return ans;
    }


}
