package leetcode.tree;

import java.util.Stack;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-23
 */
public class BSTIterator {
    TreeNode root;
    Stack<TreeNode> stack;
    TreeNode curr;

    public BSTIterator(TreeNode root) {
        this.root = root;
        stack = new Stack<>();
        curr = root;
        while (curr != null) {
            stack.push(curr);
            curr = curr.left;
        }
    }

    public int next() {
        TreeNode ans = null;
        if (!stack.isEmpty()) {
            ans = stack.pop();
            curr = ans.right;
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            return ans.val;
        }
        return Integer.MIN_VALUE;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
