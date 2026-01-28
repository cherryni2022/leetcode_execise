package leetcode.tree;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-06-12
 */
public class constructTree_427 {
    class Node {
        public boolean val;
        public boolean isLeaf;
        public Node topLeft;
        public Node topRight;
        public Node bottomLeft;
        public Node bottomRight;


        public Node() {
            this.val = false;
            this.isLeaf = false;
            this.topLeft = null;
            this.topRight = null;
            this.bottomLeft = null;
            this.bottomRight = null;
        }

        public Node(boolean val, boolean isLeaf) {
            this.val = val;
            this.isLeaf = isLeaf;
            this.topLeft = null;
            this.topRight = null;
            this.bottomLeft = null;
            this.bottomRight = null;
        }

        public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
            this.val = val;
            this.isLeaf = isLeaf;
            this.topLeft = topLeft;
            this.topRight = topRight;
            this.bottomLeft = bottomLeft;
            this.bottomRight = bottomRight;
        }
    }

    public Node construct(int[][] grid) {
        int rowCnt = grid.length;
        int colCnt = grid[0].length;
        return constructRecur(grid, 0, rowCnt-1, 0, colCnt-1);
    }

    public Node constructRecur(int[][] grid, int row_begin, int row_end,
            int col_begin, int col_end) {
        Node curr = new Node();
        boolean[] ret = isSame(grid, row_begin, row_end, col_begin, col_end);
        if (ret[0]) {
            curr.isLeaf = true;
            curr.val = ret[1];
            return curr;
        } else {
            int row_mid = row_begin + (row_end - row_begin)/2;
            int col_mid = col_begin + (col_end - col_begin)/2;
            curr.topLeft = constructRecur(grid, row_begin, row_mid, col_begin, col_mid);
            curr.topRight = constructRecur(grid, row_begin, row_mid, col_mid+1, col_end);
            curr.bottomLeft = constructRecur(grid,row_mid+1, row_end, col_begin, col_mid);
            curr.bottomRight = constructRecur(grid,row_mid+1, row_end, col_mid+1, col_end);
        }

        return curr;
    }

    public boolean[] isSame(int[][] grid, int row_begin, int row_end,
            int col_begin, int col_end) {
        int val = grid[row_begin][col_begin];
        boolean bval = val == 1 ? true : false;
        for (int i = row_begin; i <= row_end; i++) {
            for (int j = col_begin; j <= col_end; j++) {
                if (grid[i][j] != val)
                    return new boolean[]{false, false};
            }
        }

        return new boolean[]{true, bval};
    }

    public static void main(String[] args) {

    }
}
