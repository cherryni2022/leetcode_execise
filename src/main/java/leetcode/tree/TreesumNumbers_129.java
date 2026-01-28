package leetcode.tree;

import java.util.ArrayDeque;
import java.util.Stack;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-17
 * https://leetcode.cn/problems/sum-root-to-leaf-numbers/?envType=study-plan-v2&envId=top-interview-150
 * 129. 求根节点到叶节点数字之和
 *
 * 给你一个二叉树的根节点 root ，树中每个节点都存放有一个 0 到 9 之间的数字。
 * 每条从根节点到叶节点的路径都代表一个数字：
 *
 * 例如，从根节点到叶节点的路径 1 -> 2 -> 3 表示数字 123 。
 * 计算从根节点到叶节点生成的 所有数字之和 。
 *
 * 叶节点 是指没有子节点的节点。
 * 思路一: 非递归
 *
 * 思路二:递归
 */
public class TreesumNumbers_129 {

    class NodeWithSum {
        TreeNode node;
        int preSum;
        NodeWithSum(TreeNode node, int preSum) {
            this.node = node;
            this.preSum = preSum;
        }
    }

    public int sumNumbers(TreeNode root) {
        return recur(root, 0);

    }

    //返回整个tree的sum
    public int recur(TreeNode currNode, int parentValue) {
        TreeNode left = currNode.left;
        TreeNode right = currNode.right;
        if (left == null && right == null)
            return parentValue * 10 + currNode.val;
        else if (left == null) {
            return recur(right, parentValue * 10 + currNode.val);
        } else if (right == null) {
            return recur(left, parentValue * 10 + currNode.val);
        } else {
            int leftSum = recur(left, parentValue * 10 + currNode.val);
            int rightSum = recur(right, parentValue * 10 + currNode.val);
            return leftSum + rightSum;
        }
    }

    //基于queue bfs 按层遍历的过程计算
    public int nonRecur(TreeNode root) {
        int sum = 0;
        ArrayDeque<NodeWithSum> queue = new ArrayDeque<>();
        if (root != null) {
            queue.push(new NodeWithSum(root, 0));
            while (!queue.isEmpty()) {
                NodeWithSum curr = queue.pop();
                if (curr.node.left == null && curr.node.right == null) {
                    sum += curr.preSum * 10 + curr.node.val;
                } else {
                    if (curr.node.left != null) {
                        queue.push(new NodeWithSum(curr.node.left,curr.preSum *10 + curr.node.val));
                    }
                    if (curr.node.right != null) {
                        queue.push(new NodeWithSum(curr.node.right,curr.preSum *10 + curr.node
                                .val));
                    }
                }
            }
            return sum;
        } else {
            return 0;
        }
    }

    //基于stack dfs遍历
    public int nonRecur2(TreeNode root) {
        if (root == null) return 0;
        int sum = 0;
        Stack<NodeWithSum> stack = new Stack();
        stack.push(new NodeWithSum(root, 0));
        while (!stack.isEmpty()) {
            NodeWithSum curr = stack.peek();
            TreeNode tmp = curr.node;
            while (tmp.left != null) {
                NodeWithSum leftChild = new NodeWithSum(tmp.left, curr.preSum * 10 + curr
                        .node.val);
                stack.push(leftChild);
                tmp = tmp.left;
            }

        }
        return sum;
    }

    public static void main(String[] args) {
        TreesumNumbers_129 test = new TreesumNumbers_129();
        TreeNode root = new TreeNode(1);
        TreeNode left = new TreeNode(2);
        TreeNode right = new TreeNode(3);
        root.left = left;
        root.right = right;
        int ans = test.nonRecur(root);
        System.out.println("ans:" + ans);
    }
}
