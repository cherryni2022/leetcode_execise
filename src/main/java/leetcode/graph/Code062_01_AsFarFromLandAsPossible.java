package leetcode.graph;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-03-23
 * class062
 *
 * // 地图分析
 * // 你现在手里有一份大小为 n x n 的 网格 grid
 * // 上面的每个 单元格 都用 0 和 1 标记好了其中 0 代表海洋，1 代表陆地。
 * // 请你找出一个海洋单元格，这个海洋单元格到离它最近的陆地单元格的距离是最大的
 * // 并返回该距离。如果网格上只有陆地或者海洋，请返回 -1。
 * // 我们这里说的距离是「曼哈顿距离」（ Manhattan Distance）：
 * // (x0, y0) 和 (x1, y1) 这两个单元格之间的距离是 |x0 - x1| + |y0 - y1| 。
 * // 测试链接 : https://leetcode.cn/problems/as-far-from-land-as-possible/
 */
public class Code062_01_AsFarFromLandAsPossible {

    //每个位置(x,y) 的四个方向 x+move[i],y+move[i+1]
    public static int[] move = new int[] { -1, 0, 1, 0, -1 };

    //dfs 从所有的1扩散出去,每扩一层level++,最终网格中的0全访问到的时候,level即最大距离
    public int maxDistance(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;
        //queue中记录 访问的点(i,j)
        int[][] queue = new int[n*m][2];
        boolean[][] visited = new boolean[n][m];

        //记录队列进的元素到哪了
        int r = 0;
        int seas = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    visited[i][j] = true;
                    queue[r][0] = i;
                    queue[r++][1] = j;
                } else {
                    visited[i][j] = false;
                    seas++;
                }
            }
        }
        if (seas == 0 || seas == n * m) {
            return -1;
        }

        //记录出队列的index到哪了
        int l = 0;
        int level = 0;
        while (l < r) {
            level++;
            int size = r - l;
            for (int k = 0, x, y, nx, ny; k < size; k++) {
                x = queue[l][0];
                y = queue[l++][1];
                for (int i = 0; i < 4; i++) {
                    // 上、右、下、左
                    nx = x + move[i];
                    ny = y + move[i + 1];
                    if (nx >= 0 && nx < n && ny >= 0 && ny < m && !visited[nx][ny]) {
                        visited[nx][ny] = true;
                        queue[r][0] = nx;
                        queue[r++][1] = ny;
                    }
                }
            }
        }
        return level - 1;
    }
}
