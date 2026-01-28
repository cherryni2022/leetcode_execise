package leetcode.graph;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-30
 * https://leetcode.cn/problems/longest-cycle-in-a-graph/
 * 2360. 图中的最长环
 *
 * 给你一个 n 个节点的 有向图 ，节点编号为 0 到 n - 1 ，其中每个节点 至多 有一条出边。
 *
 * 图用一个大小为 n 下标从 0 开始的数组 edges 表示，节点 i 到节点 edges[i] 之间有一条有向边。如果节点 i 没有出边，那么 edges[i] == -1 。
 *
 * 请你返回图中的 最长 环，如果没有任何环，请返回 -1 。
 *
 * 一个环指的是起点和终点是 同一个 节点的路径。
 */
public class longestCycle_2360 {

    /*
    * 每个点只有一条出边 i->edge[i]
    * n个点, n条边或小于n条边
    * 1、一轮循环：从任意点v0出发dfs遍历 直到遇到环或没有出边了,遍历过程中标记已经遍历过的点
    *   dfn方法 为每个遍历过的点 从1开始重新编号
    * 2、重复循环 直到所有点都遍历过了
    * */
    public int longestCycle(int[] edges) {
        int ans = -1;
        int vertexSize = edges.length;
        int lsn = 1;
        int[] lsnArr = new int[vertexSize];
        for (int root = 0; root < vertexSize; root++) {
            //已经访问过的跳过, 0 代表未访问过的点
            if (lsnArr[root] == 0) {
                //从点root开始dfs遍历 直到结束没有出边或遇到环
                int curr = root;
                //当前root对应的lsn
                int rootId = lsn;
                while (curr != -1) {
                    //说明遇到一个已访问过的点
                    // 区分: 是当前root开始的点, 还是之前的root已访问过的点
                    if (lsnArr[curr] != 0) {
                        if (lsnArr[curr] >= rootId) {
                            ans = Math.max(ans, lsn - lsnArr[curr]);
                        }
                        break;
                    }
                    lsnArr[curr] = lsn++;
                    curr = edges[curr];
                }

            }
        }
        return ans;
    }
}
