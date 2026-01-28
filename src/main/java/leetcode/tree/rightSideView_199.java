package leetcode.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-09
 *
 * https://leetcode.cn/problems/binary-tree-right-side-view/?envType=study-plan-v2&envId=top-100-liked
 * 199. 二叉树的右视图
 * 给定一个二叉树的 根节点 root，想象自己站在它的右侧，按照从顶部到底部的顺序，返回从右侧所能看到的节点值。
 *
 */
public class rightSideView_199 {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) return ans;
        Queue<TreeNode> queue = new ArrayDeque<>();
        ((ArrayDeque<TreeNode>) queue).addLast(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode curr = ((ArrayDeque<TreeNode>) queue).pop();
                if (curr.left != null) ((ArrayDeque<TreeNode>) queue).addLast(curr.left);
                if (curr.right != null) ((ArrayDeque<TreeNode>) queue).addLast(curr.right);
                if (i == levelSize -1)
                    ans.add(curr.val);
            }
        }
        return ans;
    }
}
