package leetcode.sort.backtracing;

import java.sql.Struct;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-18
 * https://leetcode.cn/problems/n-queens/?envType=study-plan-v2&envId=top-100-liked
 * 51. N 皇后
 */
public class solveNQueens_51 {

    public List<List<String>> solveNQueens_optimaze(int n) {
        List<List<String>> ans = new ArrayList<>();
        int[] path = new int[n];
        int bitLimit = (1 << n) - 1;
        int col = 0;
        int leftDiagonals = 0;
        int rightDiagonals = 0;
        recur_bit(n, bitLimit, 0, col, leftDiagonals, rightDiagonals, path, ans);
        return ans;
    }


    //基于位图优化
    //col 1的位表示已被占col列冲突
    //leftDiagonals 1的位表示左对角的位置已被占不可用冲突
    //rightDiagonals 1的位表示右对角的位置已被占不可用冲突
    public void recur_bit(int n, int bitLimit, int rIdx,
            int col, int leftDiagonals, int rightDiagonals,
            int[] path, List<List<String>> ans) {
        if ((col & bitLimit) == bitLimit) {
            //列的位置已经填满, 说明已经找到一种方案
            ans.add(generateBoard(path, n));
            return;
        }

        //所有 1 代表可以填的位置
        int validPos = bitLimit & (~(col | leftDiagonals | rightDiagonals));
        //取每个1的位置, 再更新col, left, right

        //依次取 最右边的1位置 x & (~x + 1)
        //eg: 0011 1010 => 0000 0010
        //不过现在必须每次获取col的位置填到path中
        int colPos = 0;
        while (validPos > 0) {
//            int newCol = validPos & (~validPos + 1);
//            validPos = validPos ^ newCol;
            if ((validPos & 1) > 0) {
                path[rIdx] = colPos;
                int newCol = 1 << colPos;
                int nextCol = (col | newCol) & bitLimit;
                int nextLeft = ((leftDiagonals | newCol) << 1) & bitLimit;
                int nextRight = ((rightDiagonals | newCol) >> 1) & bitLimit;

                recur_bit(n, bitLimit, rIdx+1,
                        nextCol, nextLeft, nextRight, path, ans);
            }
            colPos++;
            validPos = validPos >> 1;
        }
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        int[] path = new int[n];
        recur(n,0, path, ans);
        return ans;
    }

    public void recur(int n, int rIdx, int[] path, List<List<String>> ans) {
        if (rIdx == n) {
            //成功找到一种方案
            ans.add(generateBoard(path, n));
            return;
        }

        for (int col = 0; col < n; col++) {
            boolean isValid = true;
            for (int i = 0; i < rIdx; i++) {
                if (!validPos(i, path[i], rIdx,col)) {
                    isValid = false;
                }
            }
            if (isValid) {
                path[rIdx] = col;
                recur(n, rIdx+1, path, ans);
                //path.remove(path.size()-1);
            }
        }
    }

    public boolean validPos(int x, int y, int cx, int cy) {
        if (x == cx || y == cy) return false;
        if (Math.abs(cx - x) == Math.abs(cy - y)) return false;
        return true;
    }

    public List<String> generateBoard(int[] queens, int n) {
        List<String> board = new ArrayList<String>();
        for (int i = 0; i < n; i++) {
            char[] row = new char[n];
            Arrays.fill(row, '.');
            row[queens[i]] = 'Q';
            board.add(new String(row));
        }
        return board;
    }

    public static void main(String[] args) {
        solveNQueens_51 test = new solveNQueens_51();
        int target = 4;

        List<List<String>> ans = test.solveNQueens(target);
        System.out.println("ans:" + ans);
    }

}
