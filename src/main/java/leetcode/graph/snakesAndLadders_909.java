package leetcode.graph;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-07-10
 * https://leetcode.cn/problems/snakes-and-ladders/description/
 *
 * 从[n-1,0] => 1 ~ n^2  每次最多能移动curr+1 ~ curr+6格,另外中间可能有梯子跳转
 * 但每轮只能使用一次梯子
 *
 * 计算最少移动次数
 *
 * 所有选择构成一颗树, 每条路径上只能有 一次是梯子跳转的位置
 */
public class snakesAndLadders_909 {

    class Info {
        boolean hasSkip = false;
        int depth = 0;
        int curr = 1;
        Info(int curr, boolean hasSkip, int depth) {
            this.curr = curr;
            this.hasSkip = hasSkip;
            this.depth = depth;
        }
    }

    //每次选择最远的curr+6 或有梯子的
    public int snakesAndLadders(int[][] board) {
        int minSkip = 0;
        int rowN = board.length;
        int colN = board[0].length;
        int maxTargetLoc = colN * colN;
        boolean[] visited = new boolean[maxTargetLoc + 1];
        Queue<Info> queue = new LinkedList<>();
        queue.offer(new Info(1,false, 0));
        while (!queue.isEmpty()) {
            Info info = queue.poll();
            int curr = info.curr;

            for (int i = 1; i <= 6; i++) {
                int next = curr + i;
                if (next > maxTargetLoc)
                    break;
                int[] rc = id2rc(next, colN); // 得到下一步的行列
                if (board[rc[0]][rc[1]] > 0) { // 存在蛇或梯子
                    next = board[rc[0]][rc[1]];
                }
                if (next == maxTargetLoc) { // 到达终点
                    return info.depth + 1;
                }
                if (!visited[next]) {
                    visited[next] = true;
                    ((LinkedList<Info>) queue).push(new Info(next, true, info.depth + 1));
                }
            }
        }
        return -1;
    }

    public int[] id2rc(int id, int n) {
        int r = (id - 1) / n, c = (id - 1) % n;
        if (r % 2 == 1) {
            c = n - 1 - c;
        }
        return new int[]{n - 1 - r, c};
    }

}
