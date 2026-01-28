package leetcode.graph;

import java.util.ArrayDeque;

import com.sun.jmx.remote.internal.ArrayQueue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-03-24
 * // 到达角落需要移除障碍物的最小数目
 * // 给你一个下标从 0 开始的二维整数数组 grid ，数组大小为 m x n
 * // 每个单元格都是两个值之一：
 * // 0 表示一个 空 单元格，
 * // 1 表示一个可以移除的 障碍物
 * // 你可以向上、下、左、右移动，从一个空单元格移动到另一个空单元格。
 * // 现在你需要从左上角 (0, 0) 移动到右下角 (m - 1, n - 1)
 * // 返回需要移除的障碍物的最小数目
 * // 测试链接 : https://leetcode.cn/problems/minimum-obstacle-removal-to-reach-corner/
 *
 * 01bfs，适用于 图中所有边的权重只有0和1两种值，
 * 求源点到目标点的最短距离时间复杂度为 0(节点数量+边的数量)，为什么不能用传统bfs?过程:
 * 1，distanceri7表示从源点到i点的最短距离，初始时所有点的distance设置为无穷大2，
 * 源点进入双端队列，distance[源点]=0
 * 双端队列 头部弹出 x，
 * 3,
 * A，如果x是目标点，返回distance[x]表示源点到目标点的最短距离
 * B，考察从x出发的每一条边，假设某边去y点，边权为w
 * 1) 如果 distance[y] > distance[x] + w，处理该边; 否则忽略该边
 * 2) 处理时，更新distance[y? = distance[x] + w
 *  如果w==0，y从头部进入双端队列。继续重复步骤3
 *  如果w==1，y从尾部进入双端队列。
 *  继续重复步骤34，双端队列为空停止
 * 正确性证明 以及 为什么不需要visited来标记节点
 */
public class Code062_03_MinimumObstacleRemovalToReachCorner {

    //不需要visited的原因是distance 只有满足条件才更新
    // distance[x][y] + grid[nx][ny] < distance[nx][ny]

    public int minimumObstacles(int[][] grid) {
        int[] move = new int[] { -1, 0, 1, 0, -1 };
        int m = grid.length;
        int n = grid[0].length;
        int[][] distance = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                distance[i][j] = Integer.MAX_VALUE;
            }
        }
        //queue中放 点的坐标
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.addFirst(new int[] {0,0});
        distance[0][0] = 0;
        while (!queue.isEmpty()) {
            int[] point = queue.pollFirst();
            int x = point[0];
            int y = point[1];
            if (x == m-1 && y==n-1) return distance[x][y];
            for (int i = 0; i < 4; i++) {
                int nx = x + move[i];
                int ny = y + move[i+1];
                if (nx >=0 && nx < m && ny >=0 && ny < n
                        && distance[x][y] + grid[nx][ny] < distance[nx][ny]) {
                    distance[nx][ny] = distance[x][y] + grid[nx][ny];
                    if (grid[nx][ny] == 0) {
                        queue.addFirst(new int[]{nx, ny});
                    } else {
                        queue.addLast(new int[] {nx, ny});
                    }
                }
            }

        }
        return -1;
    }

}
