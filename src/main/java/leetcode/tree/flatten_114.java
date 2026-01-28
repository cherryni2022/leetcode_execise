package leetcode.tree;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-09
 * https://leetcode.cn/problems/flatten-binary-tree-to-linked-list/?envType=study-plan-v2&envId=top-100-liked
 * 114. 二叉树展开为链表
 * 给你二叉树的根结点 root ，请你将它展开为一个单链表：
 *
 * 展开后的单链表应该同样使用 TreeNode ，其中 right 子指针指向链表中下一个结点，而左子指针始终为 null 。
 * 展开后的单链表应该与二叉树 先序遍历 顺序相同。
 */
public class flatten_114 {
    public void flatten1(TreeNode root) {
        recur(root);
    }

    public void flatten(TreeNode root) {
        List<TreeNode> list = new ArrayList<TreeNode>();
        Deque<TreeNode> stack = new LinkedList<TreeNode>();
        TreeNode node = root;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                list.add(node);
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            node = node.right;
        }
        int size = list.size();
        for (int i = 1; i < size; i++) {
            TreeNode prev = list.get(i - 1), curr = list.get(i);
            prev.left = null;
            prev.right = curr;
        }
    }

    class ChainInfo {
        TreeNode first = null;
        TreeNode last = null;
        ChainInfo(TreeNode first, TreeNode last) {
            this.first = first;
            this.last = last;
        }
    }
    //将curr子树展开成单链表
    public ChainInfo recur(TreeNode curr) {

        ChainInfo rightChain = null;
        ChainInfo leftChain = null;
        if (curr.right != null) rightChain = recur(curr.right);
        if (curr.left != null) leftChain = recur(curr.left);
        curr.left = null;
        if (leftChain != null) curr.right = leftChain.first;
        //leftChain的最后 + rightChain
        if (rightChain != null && leftChain != null && rightChain.first != null)
            leftChain.last.right = rightChain.first;
        if (rightChain != null && rightChain.last != null)
            return new ChainInfo(curr, rightChain.last);
        if (leftChain != null)
            return new ChainInfo(curr, leftChain.last);
        if (rightChain == null && leftChain == null)
            return new ChainInfo(curr, curr);
        return null;
    }
}
