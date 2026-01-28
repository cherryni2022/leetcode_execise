package leetcode.sort.backtracing;

import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-20
 * https://leetcode.cn/problems/word-search/?envType=study-plan-v2&envId=top-100-liked
 * 79. 单词搜索
 */
public class dictSearch_79 {

    int[] moves = {-1, 0, 1, 0, -1};

    public boolean exist(char[][] board, String word) {
        boolean ans = false;
        int M = board.length;
        int N = board[0].length;
        //记录遍历过程中状态
        boolean[][] visited = new boolean[M][N];
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                if (board[i][j] == word.charAt(0)) {
                    ans = dfs(board, word, i, j, 0, visited, M,N);
                    if (ans) return true;
                }
            }
        }
        return ans;
    }

    public boolean dfs(char[][] board, String word,
            int r, int c, int wIdx, boolean[][] visited,
            int RowSize, int ColSize) {
        if (wIdx == word.length()) {
            System.out.println("find solve r:" + r + ", c:" + c + "wIdx:" + wIdx);
            return true;
        }

        if (board[r][c] != word.charAt(wIdx)) return false;
        if (board[r][c] == word.charAt(wIdx) && wIdx == word.length()-1) return true;
        visited[r][c] = true;

        boolean ret = false;
        for (int k = 0; k < 4; k++) {
            int nextRow = r + moves[k];
            int nextCol = c + moves[k+1];
            if (0 <= nextRow && 0 <= nextCol &&
                    nextRow < RowSize && nextCol < ColSize
                && !visited[nextRow][nextCol]) {
                ret = dfs(board, word, nextRow, nextCol,
                        wIdx+1, visited, RowSize, ColSize);
                if (ret) {
                    return true;
                }
            }
        }
        visited[r][c] = false;
        return ret;
    }

    public static void main(String[] args) {
        dictSearch_79 test = new dictSearch_79();
//        String str = "aab";
        char[][] board = {{'A','B','C','E'},{'S','F','C','S'},{'A','D','E','E'}};
        String word = "ABCCED";
        boolean ans = test.exist(board, word);
        System.out.println("ans:" + ans);
    }
}

