package leetcode.sort.search;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-12
 * https://leetcode.cn/problems/search-a-2d-matrix/?envType=study-plan-v2&envId=top-100-liked
 * 74. 搜索二维矩阵
 */
public class searchMatrix_74 {

    public boolean searchMatrix(int[][] matrix, int target) {
        boolean ans = false;
        int rowSize = matrix.length;
        int colSize = matrix[0].length;
        //每个坐标 rowIdx * colSize + colIdx 唯一且连续, 且value 是递增的
        int left = 0;
        int right = (rowSize - 1) * colSize + (colSize - 1);
        while (left <= right) {
            int mid = (left + right)/2;
            int midRowIdx = mid /colSize;
            int midColIdx = mid % colSize;
            System.out.println("mid:(" + midRowIdx + "," + midColIdx + "), matrix[midRowIdx][midColIdx]:" +
                    matrix[midRowIdx][midColIdx]
                    + "," + "target:" + target);

            if (matrix[midRowIdx][midColIdx] == target) {
                ans = true;
                System.out.println("find ans:" + ans);
                break;
            } else if (matrix[midRowIdx][midColIdx] < target) {
                left = mid + 1;
                System.out.println("matrix[midRowIdx][midColIdx] < target next l:" + left);
            } else {
                right = mid - 1;
                System.out.println("matrix[midRowIdx][midColIdx] > target next right:" + right);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        searchMatrix_74 test = new searchMatrix_74();
        int[][] matrix = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        int target = 23;
        boolean ans = test.searchMatrix(matrix, target);
        System.out.println("ans: " + ans);
    }
}
