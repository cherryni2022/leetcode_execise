package leetcode.tree;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-07-01
 *
 * https://leetcode.cn/problems/construct-binary-tree-from-inorder-and-postorder-traversal/description/?envType=study-plan-v2&envId=top-interview-150
 * 106. 从中序与后序遍历序列构造二叉树
 *
 * 输入：inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
 * 输出：[3,9,20,null,null,15,7]
 *
 * 输入：inorder = [-1], postorder = [-1]
 * 输出：[-1]
 */
public class buildTree_106 {

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        return recurBuild(inorder, 0, inorder.length - 1,
                postorder, 0, postorder.length - 1);
    }

    public TreeNode recurBuild(int[] inorder, int inStart, int inEnd,
                            int[] postorder, int postStart, int postEnd) {
        if ((inStart > inEnd) || (postStart > postEnd)) {
            return null;
        }

        int rootVal = postorder[postEnd];
        int inOrderRootIndex = findVal(inorder, inStart, inEnd, rootVal);

        int leftLen = inOrderRootIndex - inStart;
        int rightLen = inEnd - inOrderRootIndex;
        TreeNode left = null;
        if (leftLen > 0)
            left = recurBuild(inorder, inStart, inOrderRootIndex - 1,
                                postorder, postStart, postStart + leftLen -1);

        TreeNode right = null;
        if (rightLen > 0)
            right = recurBuild(inorder, inOrderRootIndex + 1, inEnd,
                                    postorder, postEnd - rightLen, postEnd - 1);

        return new TreeNode(rootVal, left, right);
    }

    public int findVal(int[] inorder, int inStart, int inEnd, int findV) {
        for (int i = inStart; i <= inEnd; i++) {
            if (inorder[i] == findV)
                return i;
        }
        return -1;
    }
}
