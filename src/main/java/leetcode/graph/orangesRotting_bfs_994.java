package leetcode.graph;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-17
 * https://leetcode.cn/problems/rotting-oranges/description/?envType=study-plan-v2&envId=top-100-liked
 * 994. 腐烂的橘子
 */
public class orangesRotting_bfs_994 {

    int[] ps = {-1, 0, 1, 0, -1};
    /*
    * 从每个2 多源bfs 扩散
    * 扩散的层级最大的分钟数
    * 每个格子 可能被多个源 reach到, 需要求其最小的time
    * 扩散完用 负数代表它被感染的时间time
    * */
    public int orangesRotting(int[][] grid) {
        int rowLen = grid.length;
        int colLen = grid[0].length;
        int maxTime = 0;

        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (grid[i][j] == 2) {
                    ((LinkedList<int[]>) queue).offerLast(new int[]{i, j});
                    //代表已经处理过了
                    //2 -> -1 代表第一层
                    grid[i][j] = -1;

                } // bfs for one 2
            } //loop col
        } //loop row

        int time = 1;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            //一次遍完一层
            time++;
            for (int k = 0; k < levelSize; k++) {
                int[] position = ((LinkedList<int[]>) queue).pop();
                int row = position[0];
                int col = position[1];
                //找4个方向的位置 扩散下一层
                for (int f = 0; f < 4; f++) {
                    int nextRow = row + ps[f];
                    int nextCol = col + ps[f + 1];
                    if (inArea(nextRow, nextCol, rowLen, colLen)
                            && grid[nextRow][nextCol] == 1) {
                        grid[nextRow][nextCol] = -time;
                        ((LinkedList<int[]>) queue).offerLast(new int[] {nextRow, nextCol});
                    }
                }
            }
        }

        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (grid[i][j] == 1)
                    return -1;
                maxTime = Math.max(maxTime, Math.abs(grid[i][j]));
            }
        }
        return maxTime > 0 ? maxTime - 1 : 0;
    }

    boolean inArea(int r, int c, int rowLen, int colLen) {
        return 0 <= r && r < rowLen
                && 0 <= c && c < colLen;
    }

    public static void main(String[] args) {
        orangesRotting_bfs_994 test = new orangesRotting_bfs_994();
        int[][] grid = {{2,1,1},{1,1,0},{0,1,1}};
        int ans = test.orangesRotting(grid);
        System.out.println("ans:" + ans);
    }

}
