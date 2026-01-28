package leetcode.tree;

import java.util.Stack;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-29
 * recoverFromPreorder
 * https://leetcode.cn/problems/recover-a-tree-from-preorder-traversal/
 * 从先序遍历还原二叉树
 */
public class recoverFromPreorder_1028 {
    /*
    * "1-2--3--4-5--6--7"
    *     1
    *   2    5
    *  3 4  6 7
    * */
    public TreeNode recoverFromPreorder(String traversal) {
        if (traversal == null || traversal.length() == 0)
            return null;
        int rootVal = traversal.charAt(0);
        TreeNode root = null;
        //需要封装 TreeNode + deep
        Stack<TreeNode> stack = new Stack();
        int stackDeep = -1;
        int strDeepCnt = 0;
        int currNodeTreeDeep = 0;

        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < traversal.length(); i++) {
            char ch = traversal.charAt(i);
            if (ch == '-') {
                if (strDeepCnt == 0) {
                    //先结算前面的数字作为currNode
                    int currVal = Integer.valueOf(sb.toString());
                    TreeNode currNode = new TreeNode(currVal);
                    if (root == null) {
                        root = currNode;
                        stack.push(currNode);
                        stackDeep++;
                    } else {
                        if (stackDeep >= currNodeTreeDeep) {
                            //深度递增 加左子树
                            stack.peek().left = currNode;
                            stack.push(currNode);
                        } else {
                            //找到合适的tree的deep
                            while (stackDeep > currNodeTreeDeep) {
                                stack.pop();
                                stackDeep--;
                            }
                            stack.peek().right = currNode;
                            stack.push(currNode);
                        }
                    }
                    sb.delete(0, sb.length());
                }

                strDeepCnt++;
            } else if ( '0' <= ch && ch <= '9') {
                if (sb.length() == 0) {
                    //记录将遍历的数字的treeDeep
                    currNodeTreeDeep = strDeepCnt;
                    strDeepCnt = 0;
                }
                sb.append(ch);

            }
        }
        //结算最后一个数字
        int currVal = Integer.valueOf(sb.toString());
        TreeNode currNode = new TreeNode(currVal);

        return root;
    }

    public static void main(String[] args) {

    }
}
