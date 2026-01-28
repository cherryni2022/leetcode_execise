package leetcode.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-23
 * leetcode 210
 * https://leetcode.cn/problems/course-schedule-ii/
 *
 * leetcode 207
 * https://leetcode.cn/problems/course-schedule/?envType=study-plan-v2&envId=top-100-liked
 */
public class topoSort_210 {


    public boolean canFinish(int numCourses, int[][] prerequisites) {

        int[] inDegree = new int[numCourses];
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < prerequisites.length; i++) {
            int x = prerequisites[i][0];
            int y = prerequisites[i][1];
            graph.get(y).add(x);
            inDegree[x]++;
        }
        int processNode = 0;
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
                processNode++;
            }
        }
        if (queue.isEmpty()) return false;

        while (!queue.isEmpty()) {
            int curr = queue.pop();
            Iterator<Integer> iter =  graph.get(curr).iterator();
            while (iter.hasNext()) {
                int inNode = iter.next();
                inDegree[inNode]--;
                if (inDegree[inNode] == 0) {
                    queue.push(inNode);
                    processNode++;
                }
            }
        }

        return processNode == numCourses ? true : false;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] ans = new int[numCourses];
        int[] inDegree = new int[numCourses];
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < prerequisites.length; i++) {
            int x = prerequisites[i][0];
            int y = prerequisites[i][1];
            graph.get(y).add(x);
            inDegree[x]++;
        }

        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }
        if (queue.isEmpty()) return new int[0];

        int index = 0;
        while (!queue.isEmpty()) {
            int curr = queue.pop();
            ans[index++] = curr;
            Iterator<Integer> iter =  graph.get(curr).iterator();
            while (iter.hasNext()) {
                int inNode = iter.next();
                inDegree[inNode]--;
                if (inDegree[inNode] == 0) {
                    queue.push(inNode);
                }
            }
        }

        return index == numCourses ? ans : new int[0];
    }
}
