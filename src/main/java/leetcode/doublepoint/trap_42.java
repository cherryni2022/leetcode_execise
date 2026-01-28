package leetcode.doublepoint;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-10
 * https://leetcode.cn/problems/trapping-rain-water/?envType=study-plan-v2&envId=top-100-liked
 * 42.接雨水 最优解-双指针思路
 */
public class trap_42 {

    /*
    * 一个left指针, 一个right指针
    * 在扫的过程中记录 leftMax, rightMax
    * 当leftMax < rightMax时, 结算curr,left++
    * rightMax < leftMax时, right--
    * 因为每个点能接的雨水:min(leftMax, rightMax) - currHeight
    * leftMax < rightMax时, left指向的curr的结果 已经无法被推高
    * */
    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int ans = 0;
        while (left <= right) {
            if (leftMax <= rightMax) {
                int curr = Math.max(leftMax - height[left], 0);
                ans += curr;
                if (height[left] > leftMax) {
                    leftMax = height[left];
                }
                left++;
            } else {
                int curr = Math.max(rightMax - height[right], 0);
                ans += curr;
                if (height[right] > rightMax) {
                    rightMax = height[right];
                }
                right--;
            }
        }
        return ans;
    }
    /*
    * 对于每个点计算其左边maxHeight 和 右边maxHeight
    * 对每个点结算能接的雨水：
    * currHeight >= min(leftMax, rightMax) => 0
    * 否则 min(leftMax, rightMax) - currHeight
    * */
    public int trap1(int[] height) {
        int len = height.length;
        int[] leftMax = new int[len];
        int[] rightMax = new int[len];
        int max = 0;
        for (int i = 0; i < len; i++) {
            leftMax[i] = max;
            if (height[i] > max) {
                max = height[i];
            }
            //System.out.println("leftMax[" + i + "]:" + leftMax[i]);
        }
        max = 0;
        for (int i = len - 1; i >=0; i--) {
            rightMax[i] = max;
            if (height[i] > max) {
                max = height[i];
            }
            //System.out.println("rightMax[" + i + "]:" + rightMax[i]);
        }

        int ans = 0;
        for (int i = 0; i < len; i++) {
            int tmp = Math.min(leftMax[i],rightMax[i]) - height[i];
            ans += tmp > 0 ? tmp : 0;
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        trap_42 test = new trap_42();
        int ans = test.trap(height);
        System.out.println("ans:" + ans);
        int[] height2 = {4,2,0,3,2,5};
        int ans2 = test.trap(height2);
        System.out.println("ans2:" + ans2);
    }
}
