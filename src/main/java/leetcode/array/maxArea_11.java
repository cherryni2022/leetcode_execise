package leetcode.array;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-21
 */
public class maxArea_11 {

    /*
    * 思路1:最简单的暴力求解
    * 思路2:滑动窗口 如何滑动设计 保证计算指标maxArea是单调变化的
    * 总是移动数字较小的那个指针
    * 因为移动height较大的指针, area = (r - l) * Math.min(height[l], height[r])
    * area 只会变小
    * */
    public int maxArea(int[] height) {
        int l = 0, r = height.length - 1;
        int maxArea = 0;
        while (l < r) {
            int area = (r - l) * Math.min(height[l], height[r]);
            if (area > maxArea) {
                maxArea = area;
            }
            if (height[l] < height[r]) {
                l++;
            } else {
                r--;
            }
        }
        return maxArea;
    }

    public static void main(String[] args) {

    }
}
