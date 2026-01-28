package leetcode.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-19
 */
public class Binary_lowestCommonAncestor_236 {

    static class TreeNode {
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

    static class WrapTreeNode {
        TreeNode node;
        boolean isRightVisited = false;
        public WrapTreeNode(TreeNode node) {
            this.node = node;
        }
    }

    class Info {
        boolean findP = false;
        boolean findQ = false;
        TreeNode commonNode;
        public Info() {}
    }

    TreeNode root;
    TreeNode ans;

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

    public List<String> levelTraverse2(TreeNode root) {
        List<String> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()) {
            TreeNode curr = queue.poll();
            if (curr != null) {
                result.add(String.valueOf(curr.val));
                queue.add(curr.left);
                queue.add(curr.right);
            } else result.add("null");
        }
        return result;
    }

    class ResInfo {
        //子树的最大路径和
        int maxPathSum = Integer.MIN_VALUE;
        //以当前node为起点的最长路径
        int maxSum = 0;
        public ResInfo(){}
    }
    /*
    * 最大路径和
    * 思路：递归套路
    * ResInfo:
    * */
    public int maxPathSum(TreeNode root) {
        ResInfo res = recur_maxPathSum(root);
        return res.maxPathSum;
    }

    public ResInfo recur_maxPathSum(TreeNode node) {
        if (node == null) {
            return new ResInfo();
        }
        ResInfo leftInfo = recur_maxPathSum(node.left);
        ResInfo rightInfo = recur_maxPathSum(node.right);
        ResInfo resInfo = new ResInfo();
        int pathSum_node = node.val;

        int leftGain = Math.max(0, leftInfo.maxSum);
        int rightGain = Math.max(0, rightInfo.maxSum);
        resInfo.maxSum = node.val + Math.max(leftGain, rightGain);

        pathSum_node += leftGain;

        pathSum_node += rightGain;

        //maxPathSum: left子树maxPathSum, right子树maxPathSum, 经过curr node的最大路径
        resInfo.maxPathSum = Math.max(Math.max(pathSum_node, leftInfo.maxPathSum), rightInfo.maxPathSum);

        return resInfo;
    }

    public int pathSum(TreeNode root, int targetSum) {
        if (root == null) return 0;
        int res = dfs_path_sum(root, targetSum);
        res += pathSum(root.left, targetSum);
        res += pathSum(root.right, targetSum);

        return res;
    }

    //以node为起始的path和=target的 路径数
    public int dfs_path_sum(TreeNode node, int targetSum) {
        if (node == null) {
            return 0;
        }
        int res = 0;
        if (targetSum - node.val == 0) res++;
        res += dfs_path_sum(node.left, targetSum - node.val);
        res += dfs_path_sum(node.right, targetSum - node.val);
        return res;
    }
    /*
    * 思路1、遍历tree 把root 到p,q的路径path记下来, 找两path的最近相等node
    * 思路2、可能性
    * a. p是q的祖先 or q 是p的祖先
    * b. p, q 分别属于 root的左右子树
    * c. p,q 都属于root的左子树
    * d. p,q 都属于root的右子树
    *
    * 思路3、递归套路 递归构造Info向上返回
    * */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        //Info res = recur_find(root, p, q);
        //return res.commonNode;
        dfs(root, p, q);
        return ans;
    }

    //在root中找到p或q 为true
    private boolean dfs(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) return false;
        boolean lson = dfs(root.left, p, q);
        boolean rson = dfs(root.right, p, q);
        if ((lson && rson) || ((root.val == p.val || root.val == q.val) && (lson || rson))) {
            ans = root;
        }
        return lson || rson || (root.val == p.val || root.val == q.val);
    }

    private void norecur_dfs(TreeNode root, TreeNode p, TreeNode q) {
        LinkedList<TreeNode> pathP = new LinkedList<>();
        LinkedList<TreeNode> pathQ = new LinkedList<>();
        boolean findP = false;
        boolean findQ = false;
        Stack<WrapTreeNode> s1 = new Stack<>();
        Stack<WrapTreeNode> s2 = new Stack<>();
        TreeNode curr = root;
        s1.push(new WrapTreeNode(root));
        while (curr.left != null) {
            curr = curr.left;
            s1.push(new WrapTreeNode(curr));
        }
        while (!s1.isEmpty()) {
            WrapTreeNode tmp = s1.peek();
            if (tmp.node.right == null || tmp.isRightVisited) {
                s1.pop();
            } else {
                tmp.isRightVisited = true;
                s1.push(new WrapTreeNode(tmp.node.right));
                curr = tmp.node.right;
                while (curr.left != null) {
                    curr = curr.left;
                    s1.push(new WrapTreeNode(curr));
                }
            }
        }
    }

    //优化:需要实现剪枝, 即如果已经找到就不用再递归遍历了
    public Info recur_find(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return new Info();
        }
        System.out.println("find root:" + root.val + ", p:" + p.val + ", q:" + q.val);
        Info retInfo = new Info();
        Info leftInfo = recur_find(root.left, p, q);

        //如果已经找到则不需要再遍历right子树
        if (leftInfo != null && leftInfo.findP && leftInfo.findQ) {
            retInfo.findP = true;
            retInfo.findQ = true;
            retInfo.commonNode = leftInfo.commonNode;
            System.out.println("find ancesstor in leftTree:" + root.left.val + ", common:" +
                    leftInfo.commonNode.val);
            return retInfo;
        }
        Info rightInfo = recur_find(root.right, p, q);
        if (rightInfo != null && rightInfo.findP && rightInfo.findQ) {
            retInfo.findP = true;
            retInfo.findQ = true;
            retInfo.commonNode = rightInfo.commonNode;
            System.out.println("find ancesstor in rightTree:" + root.right.val + ", common:" +
                    rightInfo.commonNode.val);
        } else if (leftInfo != null && rightInfo != null && (
                (leftInfo.findP && rightInfo.findQ)
                || (leftInfo.findQ && rightInfo.findP)
                )) {
            retInfo.findP = true;
            retInfo.findQ = true;
            retInfo.commonNode = root;
            System.out.println("find p,q in left and right, ancesstor is curr_root:" + root
                    .val + ", common:" + root.val);
        } else if (root.val == p.val && leftInfo != null && leftInfo.findQ) {
            retInfo.findP = true;
            retInfo.findQ = true;
            retInfo.commonNode = root;
            System.out.println("find curr.val=p_" + p.val + ", left findQ_" + q.val);
        } else if (root.val == p.val && rightInfo != null && rightInfo.findQ) {
            retInfo.findP = true;
            retInfo.findQ = true;
            retInfo.commonNode = root;
            System.out.println("find curr.val=p_" + p.val + ", right findQ_" + q.val);
        } else if (root.val == q.val && leftInfo != null && leftInfo.findP) {
            retInfo.findP = true;
            retInfo.findQ = true;
            retInfo.commonNode = root;
            System.out.println("find curr.val=q_" + q.val + ", left findP_" + p.val);
        } else if (root.val == q.val && rightInfo != null && rightInfo.findP) {
            retInfo.findP = true;
            retInfo.findQ = true;
            retInfo.commonNode = root;
            System.out.println("find curr.val=q_" + q.val + ", right findP_" + p.val);
        } else if (root.val == p.val) {
            retInfo.findP = true;
            System.out.println("find curr.val=p_" + p.val + ", ret findP=true");
        } else if (root.val == q.val) {
            retInfo.findQ = true;
            System.out.println("find curr.val=q_" + q.val + ", ret findQ=true");
        } else {
            //只找到一个或没找到 把left和right的综合info 向上传

            if ((leftInfo != null && leftInfo.findP) ||
                    (rightInfo != null && rightInfo.findP))
                retInfo.findP = true;
            if ((leftInfo != null && leftInfo.findQ) ||
                    (rightInfo != null && rightInfo.findQ))
                retInfo.findQ = true;
        }
        return retInfo;
    }

    public static void main(String[] args) {
        /*int[] preorder = {3,5, 6, 2, 7, 4, 1, 0, 8};
        int[] inorder = {6,5, 7,2,4,3,0,1,8};*/
        int[] preorder = {10, 10, 2, 10, 10, 10};
        int[] inorder = {10, 10, 10, 2, 10, 10};

        Binary_lowestCommonAncestor_236 test = new Binary_lowestCommonAncestor_236();
        TreeNode root = test.buildTree(preorder, inorder);
        List<String> result = test.levelTraverse2(root);
        System.out.println("tree levelTraverse:" + result.toString());

        /*TreeNode p = new TreeNode(5);
        TreeNode q = new TreeNode(4);
        TreeNode ret = test.lowestCommonAncestor(root, p, q);
        if (ret != null)
            System.out.println("lowestCommonAncestor :" + ret.val);
        else
            System.out.println("lowestCommonAncestor find fail");*/
    }
}
