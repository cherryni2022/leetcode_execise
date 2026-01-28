package leetcode.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-15
 * https://leetcode.cn/problems/network-delay-time/
 * 743. 网络延迟时间
 *
 * https://leetcode.cn/problems/path-with-minimum-effort/
 * 1631. 最小体力消耗路径
 */
public class Dijkstra {

    class DistanceInfo {
        int node;
        int distance;

        public DistanceInfo(int node, int distance) {
            this.node = node;
            this.distance = distance;
        }
    }

    //时间复杂度m * log(m), 还可以优化成 m * log(n) 即基于堆+反向索引 -- 建图采用反式前向星
    public int networkDelayTime(int[][] times, int n, int k) {
        //一个distance 数组
        //一个visited数组
        //一个小根堆

        int[] distance = new int[n+1];
        boolean[] visited = new boolean[n+1];
        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(visited, false);
        distance[k] = 0;

        //构建图
        /*ArrayList<ArrayList<int[]>> graph = new ArrayList();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<int[]>());
        }
        for (int[] edge : times) {
            graph.get(edge[0]).add(new int[] {edge[1], edge[2]});
        }
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b) -> a[1] - b[1]);*/

        ArrayList<ArrayList<DistanceInfo>> graph = new ArrayList();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<DistanceInfo>());
        }
        for (int[] edge : times) {
            graph.get(edge[0]).add(new DistanceInfo(edge[1], edge[2]));
        }

        PriorityQueue<DistanceInfo> minHeap =
                new PriorityQueue<DistanceInfo>((a,b) -> a.distance - b.distance);

        minHeap.add(new DistanceInfo(k, 0));

        while (!minHeap.isEmpty()) {
            //从堆中 弹出目前到 start 最小距离的node
            DistanceInfo curr = minHeap.poll();
            if (visited[curr.node]) continue;
            visited[curr.node] = true;
            //看这个node 的所有邻居
            for (DistanceInfo nInfo : graph.get(curr.node)) {
                int newNode = nInfo.node;
                int edgeDistance = nInfo.distance;
                //如果curr点的邻居点v 的distance 更小了就更新
                if (!visited[newNode] && distance[curr.node] + edgeDistance < distance[newNode]) {
                    distance[newNode] = distance[curr.node] + edgeDistance;
                    minHeap.add(new DistanceInfo(newNode, distance[newNode]));
                }
            }
        }
        int ans = Integer.MIN_VALUE;
        for (int i = 1; i <= n; i++) {
            if (distance[i] == Integer.MAX_VALUE)
                return -1;
            ans = Math.max(distance[i], ans);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[][] times = {{2,1,1},{2,3,1},{3,4,1}};
        int n = 4;
        int k = 2;
        Dijkstra test = new Dijkstra();
        int ans = test.networkDelayTime(times, n, k);
        System.out.println("ans:" + ans);
    }

}
