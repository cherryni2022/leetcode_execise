package leetcode.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-18
 * leetcode 105
 * build tree from preorder and inorder
 */
public class BinaryTree_build_105 {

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

    //tree 的逐层遍历
    public List<Integer> levelTraverse(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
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

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                TreeNode curr = queue.poll();
                level.add(curr.val);
                if (curr.left != null)
                    queue.offer(curr.left);
                if (curr.right != null)
                    queue.offer(curr.right);
            }
            result.add(level);
        }
        return result;
    }

    class ValidBSTInfo {
        int minV = 0;
        int maxV = 0;
        boolean isValidBST = false;
        public ValidBSTInfo() {}

        public String toString() {
            return "ValidBSTInfo: {minV:" + minV + ", maxV:" + maxV + ",isValid:" + isValidBST +
                    "}";
        }
    }
    /*
    * leetcode_98
    * 验证二叉搜索树
     * */
    public boolean isValidBST(TreeNode root) {
        return recurValidBST(root).isValidBST;
    }

    public ValidBSTInfo recurValidBST(TreeNode root) {
        if (root == null) {
            ValidBSTInfo ret = new ValidBSTInfo();
            ret.isValidBST = true;
            return ret;
        }
        ValidBSTInfo leftInfo = recurValidBST(root.left);
        ValidBSTInfo rightInfo = recurValidBST(root.right);

        ValidBSTInfo retInfo = new ValidBSTInfo();

        boolean isLeftOk = root.left != null ? leftInfo.maxV < root.val : true;
        boolean isRightOk = root.right != null ? rightInfo.minV > root.val : true;
        System.out.println("currNode.val:" + root.val + ",isLeftOk:" + isLeftOk + ", isRightOk:"
                + isRightOk);
        if (leftInfo.isValidBST && rightInfo.isValidBST
                && isLeftOk && isRightOk) {
            retInfo.isValidBST = true;
            System.out.println("currNode.val:" + root.val + ",isValidBST:" + retInfo.isValidBST);
        }
        if (root.left != null && root.right != null) {
            retInfo.minV = Math.min(root.val, Math.min(leftInfo.minV, rightInfo.minV));
            retInfo.maxV = Math.max(root.val, Math.max(leftInfo.maxV, rightInfo.maxV));
        } else if (root.left == null && root.right == null) {
            retInfo.minV = root.val;
            retInfo.maxV = root.val;
        } else if (root.left == null) {
            retInfo.minV = Math.min(root.val, rightInfo.minV);
            retInfo.maxV = Math.max(root.val, rightInfo.maxV);
        } else if (root.right == null) {
            retInfo.minV = Math.min(root.val, leftInfo.minV);
            retInfo.maxV = Math.max(root.val, leftInfo.maxV);
        }
        System.out.println("currNode.val:" + root.val + ", ValidBSTInfo:" + retInfo);
        return retInfo;
    }

    public TreeNode buildTreeTmp() {
        TreeNode root = new TreeNode(2);
        TreeNode left = new TreeNode(1);
        TreeNode right = new TreeNode(3);
        root.left = left;
        root.right = right;
        return root;
    }
    /*
        leetcode 104
        深度优先
     */
    public int maxDepth(TreeNode root) {
        if (root == null)
            return 0;
        int maxDepth = 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
        return maxDepth;
    }

    /*
        leetcode 104
        广度优先
     */
    public int maxDepth2(TreeNode root) {
        if (root == null)
            return 0;
        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        queue.offer(root);
        int maxDepth = 0;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            while (levelSize > 0) {
                TreeNode curr = ((LinkedList<TreeNode>) queue).pop();
                if (curr.left != null) {
                    queue.offer(curr.left);
                }
                if (curr.right != null) {
                    queue.offer(curr.right);
                }
                levelSize--;
            }
            //一层遍历完
            maxDepth++;
        }
        return maxDepth;
    }



    public static void main(String[] args) {
        //input: preOrder
        /*int[] preorder = {3,9,20,15,7};
        int[] inorder = {9,3,15,20,7};
        BinaryTree_build_105 test = new BinaryTree_build_105();
        TreeNode root = test.buildTree(preorder, inorder);
        List<Integer> result = test.levelTraverse(root);
*/
        int[] preorder = {3,5, 6, 2, 7, 4, 1, 0, 8};
        int[] inorder = {6,5, 7,2,4,3,0,1,8};
        BinaryTree_build_105 test = new BinaryTree_build_105();
        TreeNode root = test.buildTree(preorder, inorder);
        List<Integer> result = test.levelTraverse(root);
        System.out.println("tree levelTraverse:" + result);
        /*BinaryTree_build_105 test = new BinaryTree_build_105();
        TreeNode root = test.buildTreeTmp();
        boolean isValid = test.isValidBST(root);
        System.out.println("result rootTree isValid:" + isValid);*/
    }
}
