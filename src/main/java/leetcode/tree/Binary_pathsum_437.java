package leetcode.tree;

import java.util.HashMap;
import java.util.Map;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-18
 */
public class Binary_pathsum_437 {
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
    public Binary_pathsum_437(){}

    // 两次递归,时间复杂度O(n^2)
    public int pathSum2(TreeNode root, int targetSum) {
        if (root == null) return 0;
        int res = dfs_path_sum(root, targetSum);
        res += pathSum(root.left, targetSum);
        res += pathSum(root.right, targetSum);

        return res;
    }

    //以node为起始的path和=target的 路径数
    public int dfs_path_sum(TreeNode node, long targetSum) {
        if (node == null) {
            return 0;
        }
        int res = 0;
        if (targetSum - node.val == 0) res++;
        res += dfs_path_sum(node.left, targetSum - node.val);
        res += dfs_path_sum(node.right, targetSum - node.val);
        return res;
    }


    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefix = new HashMap<Long, Integer>();
        prefix.put(0L, 1);
        return dfs(root, prefix, 0, targetSum);
    }

    //一次递归, 时间复杂度O(N)
    //将遍历过程中从root到currNode path的前缀和记录
    public int dfs(TreeNode root, Map<Long, Integer> prefix, long curr, int targetSum) {
        if (root == null) {
            return 0;
        }

        int ret = 0;
        curr += root.val;

        ret = prefix.getOrDefault(curr - targetSum, 0);
        prefix.put(curr, prefix.getOrDefault(curr, 0) + 1);
        ret += dfs(root.left, prefix, curr, targetSum);
        ret += dfs(root.right, prefix, curr, targetSum);
        //从root到currNode 这条路径遍历完要把结果退回
        prefix.put(curr, prefix.getOrDefault(curr, 0) - 1);

        return ret;
    }

}
