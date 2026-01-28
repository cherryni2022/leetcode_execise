package leetcode.company;

import java.util.Arrays;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-29
 * 一个数组arr 由 0~9 数字构成, 但不一定都包含
 * 一个limit, 由arr中数字(数字都可以无限重复用)构造一个数 num < limit 尽量逼近limit
 * num <= limit-1
 */
public class byteDance {
    /*
    * arr [2,5,8], limit 266781 => 255558
    * limit  41 => 28
    * limit 222221 => 88888
    *
    * 有几种情况:
    * 1、能构造 num = limit-1
    * 2、位数相同:
    * 3、位数小一位: 用arr中最大数字生成
    *
    * 从高位到低位 每位数字 尽量 追平
    * 如果追不平, 当前位试图减小(在arr中找小于currDigital的)
    * 如果当前位无法减小了, 只能降一位
    * */
    public int generate(int[] arr, int limit) {
        int ans = 0;
        //arr 先按数字排序
        Arrays.sort(arr);
        limit--;
        //将limit的位数计算出来, 方便后面提取limit每一位的数字
        // 34567 => 10000
        int digitalNum = 1;
        while (digitalNum < limit/10) {
            digitalNum *= 10;
        }
        /* 这种写法可能溢出
        * while (digitalNum < limit) {
            digitalNum *= 10;
            }
          digitalNum = digitalNum/10;
        * */

        ans = process(arr, limit, digitalNum);
        if (ans == -1) {
            //比limit少一位, 用arr中最大的数字组成
            int offset = digitalNum / 10;
            int rest = 0;
            while (offset > 0) {
                rest = rest * 10 + arr[arr.length - 1];
                offset = offset/10;
            }
            return rest;
        }
        return ans;
    }

    //能拼出与limit 位数一样 返回最大的数, 否则返回-1
    // limit 56789, digitalNum 10000
    public int process(int[] arr, int limit, int digitalNum) {

        if (digitalNum == 0) {
            //到达这里 已经处理完整个limit的所有位数,即找到能拼出limit的方法
            return limit;
        }
        //limit 56789, digitalNum 10000
        //抽取当前位数的数字 5
        int currDigital = (limit/digitalNum) % 10;
        int pos = find(arr, currDigital);
        if (pos == -1) {
            return -1;
        } else if (arr[pos] == currDigital) {
            //当前位能找到一个相等的数,继续看 低一位
            int ans = process(arr, limit, digitalNum/10);
            if (ans != -1) {
                return ans;
            } else if (pos > 0) {
                //当前位还可以下降
                int rest = arr[pos-1];
                //todo 还有高位要带上
                while (digitalNum/10 > 0) {
                    rest = rest * 10 + arr[arr.length - 1];
                    digitalNum = digitalNum/10;
                }
                return rest;
            } else {
                return -1;
            }
        } else {
            //arr[pos] < currDigital
            // arr [2,5,8] limit 56478 比如高位4 只找到一个2, 那么低位全用最大数字构造
            //todo 还有高位要带上
            int rest = arr[pos];
            while (digitalNum/10 > 0) {
                rest = rest * 10 + arr[arr.length - 1];
                digitalNum = digitalNum/10;
            }
            return rest;
        }
    }

    //在arr中找 <=x 的最大值的index
    public int find(int[] arr, int x) {
        if (x < arr[0])
            return -1;
        int left = 0;
        int right = arr.length - 1;
        int ans = -1;
        while (left <= right) {
            int mid = left + (right - left)/2;
            if (arr[mid] <= x) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {

    }
}
