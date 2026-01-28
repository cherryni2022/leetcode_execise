package leetcode.graph;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-17
 * https://leetcode.cn/problems/number-of-islands/?envType=study-plan-v2&envId=top-100-liked
 * 200. 岛屿数量
 */
public class numIslands_bfs_200 {

    int[] ps = {-1, 0, 1, 0, -1};
    public int numIslands_bfs(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }
        int num_islands = 0;
        int rowLen = grid.length;
        int colLen = grid[0].length;
        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (grid[i][j] == '1') {
                    num_islands++;
                    Queue<int[]> queue = new LinkedList<>();
                    ((LinkedList<int[]>) queue).offerLast(new int[]{i, j});
                    grid[i][j] = '2';
                    while (!queue.isEmpty()) {
                        int[] position = ((LinkedList<int[]>) queue).pop();
                        int row = position[0];
                        int col = position[1];
                        for (int k = 0; k < 4; k++) {
                            int nextRow = row + ps[k];
                            int nextCol = col + ps[k + 1];
                            if (inArea(nextRow, nextCol, rowLen, colLen)
                                    && grid[nextRow][nextCol] == '1') {
                                ((LinkedList<int[]>) queue).offerLast(new int[] {nextRow, nextCol});
                                grid[nextRow][nextCol] = '2';
                            }
                        }
                    }
                }
            }
        }
        return num_islands;
    }

    //dfs
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }
        int num_islands = 0;
        int rowLen = grid.length;
        int colLen = grid[0].length;
        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (grid[i][j] == '1') {
                    dfs(grid, i, j, rowLen, colLen);
                    num_islands++;
                }
            }
        }
        return num_islands;
    }

    void dfs(char[][] grid, int r, int c, int rowLen, int colLen) {
        // 判断 base case
        if (r < 0 || c < 0 || r >= rowLen || c >= colLen || grid[r][c] == '0') {
            return;
        }

        // 如果这个格子不是岛屿，直接返回
        if (grid[r][c] != '1') {
            return;
        }
        grid[r][c] = '2'; // 将格子标记为「已遍历过」

        // 访问上、下、左、右四个相邻结点
        dfs(grid, r - 1, c, rowLen, colLen);
        dfs(grid, r + 1, c, rowLen, colLen);
        dfs(grid, r, c - 1, rowLen, colLen);
        dfs(grid, r, c + 1, rowLen, colLen);
    }

    // 判断坐标 (r, c) 是否在网格中
    boolean inArea(int r, int c, int rowLen, int colLen) {
        return 0 <= r && r < rowLen
                && 0 <= c && c < colLen;
    }

    public static void main(String[] args) {
        numIslands_bfs_200 test = new numIslands_bfs_200();


    }
}
