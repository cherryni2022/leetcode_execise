package leetcode.tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-15
 * 144. 二叉树的前序遍历: https://leetcode.cn/problems/binary-tree-preorder-traversal/
 * 94. 二叉树的中序遍历: https://leetcode.cn/problems/binary-tree-inorder-traversal/
 * 145. 二叉树的后序遍历: https://leetcode.cn/problems/binary-tree-postorder-traversal/
 *
 */
public class BinaryTree_inorderTraversal_094 {
    class TreeNode {
         int val;
         TreeNode left;
         TreeNode right;
         TreeNode() {}
         TreeNode(int val) { this.val = val; }
         TreeNode(int val, TreeNode left, TreeNode right) {
             this.val = val;
             this.left = left;
             this.right = right;
         }
     }
    TreeNode root;
    public BinaryTree_inorderTraversal_094() {

    }

    //中序遍历
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        recurInorder(root, result);
        nonRecurInorder(root, result);
        return result;
    }

    //中序遍历-递归
    public void recurInorder(TreeNode node, List<Integer> result) {

        if (node.left != null) {
            recurInorder(node.left, result);
        }
        result.add(node.val);
        if (node.right != null) {
            recurInorder(node.right, result);
        }
    }

    //中序遍历-非递归 done 基于stack实现
    public void nonRecurInorder(TreeNode root, List<Integer> result) {
        TreeNode curr = root;
        if (root == null) return;
        Stack<TreeNode> stack = new Stack<>();
        stack.push(curr);
        while (curr.left != null) {
            curr = curr.left;
            stack.push(curr);
        }
        while (!stack.empty()) {
            curr = stack.pop();
            result.add(curr.val);
            if (curr.right != null) {
               stack.push(curr.right);
               curr = curr.right;
                while (curr.left != null) {
                    curr = curr.left;
                    stack.push(curr);
                }
            }
        }
    }

    public void nonRecurInorder2(TreeNode root, List<Integer> result) {
        if (root == null) return;
        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;
        //栈是空 并且 子树为空结束
        //1、子树头不为空,则左边进栈 直到没有左子树
        //2、出栈打印或收集结果, 来到结点的right子树, 重复1
        while (!stack.isEmpty() || curr != null) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.left;
            } else {
                curr = stack.pop();
                result.add(curr.val);
                curr = curr.right;
            }
        }
    }

    //先序遍历-递归
    public void recurPreorder(TreeNode node, List<Integer> result) {

        result.add(node.val);
        if (node.left != null) {
            recurPreorder(node.left, result);
        }

        if (node.right != null) {
            recurPreorder(node.right, result);
        }
    }

    //todo test
    //先序遍历-非递归
    public void nonRecurPreorder(TreeNode root, List<Integer> result) {
        TreeNode curr = root;
        if (root == null) return;
        Stack<TreeNode> stack = new Stack<>();
        stack.push(curr);
        result.add(curr.val);
        while (curr.left != null) {
            curr = curr.left;
            //每次入栈的时候 收集到result或打印
            stack.push(curr);
            result.add(curr.val);
        }
        while (!stack.empty()) {
            curr = stack.pop();
            if (curr.right != null) {
                stack.push(curr.right);
                curr = curr.right;
                result.add(curr.val);
                while (curr.left != null) {
                    curr = curr.left;
                    stack.push(curr);
                    result.add(curr.val);
                }
            }
        }
    }

    //每次出栈收集到result或打印
    //先stack.push(right), 后stack.push(left)
    // 用一个栈完成先序遍历
    // 测试链接 : https://leetcode.cn/problems/binary-tree-preorder-traversal/
    public void nonRecurPreorder2(TreeNode root, List<Integer> result) {

        if (root == null) return;
        TreeNode curr = root;
        Stack<TreeNode> stack = new Stack<>();
        stack.push(curr);
        while (!stack.isEmpty()) {
            //每次出栈收集到result或打印
            //先stack.push(right), 后stack.push(left)
            TreeNode node = stack.pop();
            result.add(node.val);
            if (node.right != null) stack.push(node.right);
            if (node.left != null) stack.push(node.left);
        }
    }

    // 两个栈实现非递归后序遍历
    // 之前先序遍历 中,左,右 => 入栈顺序变成先stack.push(left), 后stack.push(right)
    // 则stack1 输出是中,右,左 => 结果收集到stack2,这样结果倒过来就是 左右中
    public void nonRecurPostOrder2(TreeNode root, List<Integer> result) {

        if (root == null) return;
        TreeNode curr = root;
        Stack<TreeNode> stack = new Stack<>();
        Stack<Integer> collect = new Stack<>();
        stack.push(curr);
        while (!stack.isEmpty()) {
            //每次出栈收集到result或打印
            //先stack.push(right), 后stack.push(left)
            TreeNode node = stack.pop();
            collect.push(node.val);
            if (node.left != null) stack.push(node.left);
            if (node.right != null) stack.push(node.right);
        }
        while (!collect.isEmpty()) {
            result.add(collect.pop());
        }
    }

    //后序遍历-递归
    public void recurPostorder(TreeNode node, List<Integer> result) {

        if (node.left != null) {
            recurPostorder(node.left, result);
        }

        if (node.right != null) {
            recurPostorder(node.right, result);
        }
        result.add(node.val);
    }

    //后序遍历-非递归
    public void nonRecurPostorder(TreeNode root, List<Integer> result) {
        if (root == null) return;
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);
        TreeNode lastProcess = root;
        TreeNode curr;
        while (!stack.isEmpty()) {
            curr = stack.peek();
            if (curr.left != null
                    && lastProcess != curr.left
                    && lastProcess != curr.right) {
                //curr的左子树还没处理过
                stack.push(curr.left);
            } else if (curr.right != null
                    && lastProcess != curr.right) {
                //curr的右子树还没处理过
                stack.push(curr.right);
            } else {
                //curr的左右子树都处理过了
                lastProcess = stack.pop();
                result.add(lastProcess.val);
            }
        }
    }

    //leetcode_105 从前序和中序遍历序列中构造二叉树
    /*
    * 输入: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
    * 输出: [3,9,20,null,null,15,7]
    * */
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        TreeNode root = recurBuildTree(preorder, inorder,
                0, preorder.length - 1,
                0, inorder.length - 1);
        return root;
    }

    public TreeNode recurBuildTree(int[] preorder, int[] inorder,
            int preStartIdx, int preEndIdx,
            int inStartIdx, int inEndIdx) {
        if(inEndIdx < inStartIdx) {
            return null;
        }
        //从前序序列中拿到currNode val
        int currVal = preorder[preStartIdx];
        TreeNode curr = new TreeNode(currVal);
        //从中序序列中 找到currNode val, 找到left 和 right的分界线
        int findIdx = inStartIdx;
        for (findIdx = inStartIdx; findIdx <= inEndIdx; findIdx++) {
            if (inorder[findIdx] == currVal) {
                //找到分界线了
                break;
            }
        }
        int leftInStartIdx = inStartIdx;
        //注意如果findIdx == inStartIdx 则没有left子树
        int leftInEndIdx = findIdx - 1;
        int leftPreStartIdx = preStartIdx + 1;
        int leftPreEndIdx = leftPreStartIdx + (leftInEndIdx - leftInStartIdx);
        //至少还有一个node
        if (leftInStartIdx <= leftInEndIdx) {
            TreeNode left = recurBuildTree(preorder, inorder,
                    leftPreStartIdx, leftPreEndIdx,
                    leftInStartIdx, leftInEndIdx);
            curr.left = left;
        }

        int rightInStartIdx = findIdx + 1;
        int rightInEndIdx = inEndIdx;
        int rightPreStartIdx = leftPreEndIdx + 1;
        int rightPreEndIdx = preEndIdx;
        if (rightInStartIdx <= rightInEndIdx) {
            TreeNode right = recurBuildTree(preorder, inorder,
                    rightPreStartIdx, rightPreEndIdx,
                    rightInStartIdx, rightInEndIdx);
            curr.right = right;
        }
        return curr;
    }

    public List<Integer> levelTraverse(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedBlockingQueue<>();
        queue.add(root);
        while(!queue.isEmpty()) {
            TreeNode curr = queue.poll();
            result.add(curr.val);
            if (curr.left != null) {
                queue.add(curr.left);
            }
            if (curr.right != null) {
                queue.add(curr.right);
            }
        }
        return result;
    }
    /*
    * 输入：root = [1,null,2,3]
    * 输出：[1,3,2]
    * */
    public static void main(String[] args) {
        //input: preOrder
        int[] preorder = {3,9,20,15,7};
        int[] inorder = {9,3,15,20,7};
        BinaryTree_inorderTraversal_094 test = new BinaryTree_inorderTraversal_094();
        TreeNode root = test.buildTree(preorder, inorder);
        List<Integer> result = test.levelTraverse(root);

    }
}
