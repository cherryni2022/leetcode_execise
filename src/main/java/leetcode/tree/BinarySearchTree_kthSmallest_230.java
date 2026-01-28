package leetcode.tree;

import java.util.List;
import java.util.Stack;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-20
 */
public class BinarySearchTree_kthSmallest_230 {

    class Info {
        int nodeCnt = 0;
        int kthSmallest = Integer.MIN_VALUE;
    }
    int kthSmallest = Integer.MIN_VALUE;
    int count = 0;
    /*
    * 思路1：递归找
    *  1、kthSmallest 在root左子树
    *  2、kthSmallest 是root
    *  3、kthSmallest 在root右子树
    *  思路2：中序遍历第k个数
    * */
    public int kthSmallest(TreeNode root, int k) {

        return nonRecur_kthSmallest(root, k);
    }

    //中序遍历非递归
    public int nonRecur_kthSmallest(TreeNode root, int k) {
        TreeNode curr = root;
        int left_kthSmallest = Integer.MIN_VALUE;
        int cnt = 0;
        if (root == null) return Integer.MIN_VALUE;
        Stack<TreeNode> stack = new Stack<>();
        stack.push(curr);
        while (curr.left != null) {
            curr = curr.left;
            stack.push(curr);
        }
        while (!stack.empty()) {
            curr = stack.pop();
            cnt++;
            if (cnt >= k) {
                left_kthSmallest = curr.val;
                return left_kthSmallest;
            }
            if (curr.right != null) {
                stack.push(curr.right);
                curr = curr.right;
                while (curr.left != null) {
                    curr = curr.left;
                    stack.push(curr);
                }
            }
        }
        return left_kthSmallest;
    }

    int res, k;
    //中序遍历递归
    void dfs(TreeNode root) {
        if (root == null) return;
        dfs(root.left);
        if (k == 0) return;
        if (--k == 0) res = root.val;
        dfs(root.right);
    }
    public int kthSmallest2(TreeNode root, int k) {
        this.k = k;
        dfs(root);
        return res;
    }

    public static void main(String[] args) {

    }
}
